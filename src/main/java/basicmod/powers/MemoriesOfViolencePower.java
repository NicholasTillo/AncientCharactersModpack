package basicmod.powers;

import basemod.BaseMod;
import basemod.ReflectionHacks;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.Hitbox;
import com.megacrit.cardcrawl.helpers.input.InputHelper;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import static basicmod.BasicMod.makeID;

//The top card of the discard pile is shown above the discard pile. Drag it to play it at its normal cost; it Exhausts.
//Grabbing it moves it into the hand and starts the game's own card drag, so targeting and playing work as usual.
//Letting go without playing puts it back on top of the discard pile.
public class MemoriesOfViolencePower extends BasePower {
    public static final String POWER_ID = makeID(MemoriesOfViolencePower.class.getSimpleName());

    private static final float PREVIEW_SCALE = 0.4f;
    private static final float HOVER_SCALE = 0.5f;
    private static final Hitbox hb = new Hitbox(AbstractCard.IMG_WIDTH * PREVIEW_SCALE, AbstractCard.IMG_HEIGHT * PREVIEW_SCALE);

    //The card currently being dragged out of the discard pile, if any.
    private static AbstractCard grabbed;

    public MemoriesOfViolencePower(AbstractCreature owner) {
        super(POWER_ID, PowerType.BUFF, false, owner, -1);
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0];
    }

    private static float previewX() {
        return Settings.WIDTH - 90f * Settings.scale;
    }

    private static float previewY() {
        return 330f * Settings.scale;
    }

    private static boolean active(AbstractPlayer p) {
        return p.hasPower(POWER_ID)
                && !p.discardPile.isEmpty()
                && AbstractDungeon.getCurrRoom() != null
                && AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT
                && !AbstractDungeon.isScreenUp
                && !AbstractDungeon.actionManager.turnHasEnded;
    }

    private static void grab(AbstractPlayer p, AbstractCard c) {
        if (p.hand.size() >= BaseMod.MAX_HAND_SIZE) {
            p.createHandIsFullDialog();
            return;
        }
        p.discardPile.removeCard(c);
        p.hand.addToTop(c);
        c.exhaustOnUseOnce = true;
        c.lighten(true);
        c.applyPowers();
        grabbed = c;

        //Same fields clickAndDragCards sets when a card in hand is picked up.
        p.hoveredCard = c;
        p.isDraggingCard = true;
        ReflectionHacks.setPrivate(p, AbstractPlayer.class, "isHoveringCard", true);
        ReflectionHacks.setPrivate(p, AbstractPlayer.class, "passedHesitationLine", false);
        ReflectionHacks.setPrivate(p, AbstractPlayer.class, "hoverStartLine", InputHelper.mY + 140f * Settings.scale);
        c.targetDrawScale = 0.7f;
        CardCrawlGame.sound.play("CARD_OBTAIN");
    }

    //Not played: back on top of the discard pile. Added straight to the list so it doesn't count as a new discard (Buried Alive).
    private static void putBack(AbstractPlayer p) {
        AbstractCard c = grabbed;
        grabbed = null;
        c.exhaustOnUseOnce = false;
        p.hand.removeCard(c);
        p.discardPile.group.add(c);
        p.hand.refreshHandLayout();
    }

    @SpirePatch(clz = AbstractPlayer.class, method = "updateInput")
    public static class GrabFromDiscard {
        @SpirePrefixPatch
        public static void Prefix(AbstractPlayer p) {
            if (!active(p)) return;
            hb.move(previewX(), previewY());
            hb.update();
            if (hb.hovered && InputHelper.justClickedLeft && !p.isDraggingCard && !p.inSingleTargetMode) {
                InputHelper.justClickedLeft = false;
                grab(p, p.discardPile.getTopCard());
            }
        }
    }

    @SpirePatch(clz = AbstractPlayer.class, method = "renderHand")
    public static class RenderPreview {
        @SpirePrefixPatch
        public static void Prefix(AbstractPlayer p, SpriteBatch sb) {
            if (!active(p)) return;
            AbstractCard c = p.discardPile.getTopCard();
            float scale = hb.hovered ? HOVER_SCALE : PREVIEW_SCALE;
            c.current_x = c.target_x = previewX();
            c.current_y = c.target_y = previewY();
            c.drawScale = c.targetDrawScale = scale;
            c.angle = c.targetAngle = 0f;
            c.lighten(true);
            c.render(sb);
        }
    }

    //playCard clears hoveredCard; if it's the grabbed card, it was played, so stop tracking it.
    @SpirePatch(clz = AbstractPlayer.class, method = "playCard")
    public static class WasPlayed {
        @SpirePrefixPatch
        public static void Prefix(AbstractPlayer p) {
            if (grabbed != null && p.hoveredCard == grabbed) grabbed = null;
        }
    }

    @SpirePatch(clz = AbstractPlayer.class, method = "releaseCard")
    public static class LetGo {
        private static boolean wasGrabbed;

        @SpirePrefixPatch
        public static void Prefix(AbstractPlayer p) {
            wasGrabbed = grabbed != null && p.hoveredCard == grabbed;
        }

        @SpirePostfixPatch
        public static void Postfix(AbstractPlayer p) {
            if (wasGrabbed) putBack(p);
            wasGrabbed = false;
        }
    }
}
