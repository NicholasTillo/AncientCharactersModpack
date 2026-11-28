package basicmod.powers;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import static basicmod.BasicMod.makeID;

//For the rest of combat, every card is free. X cards get X = all your energy, without spending it.
public class FreedomPower extends BasePower {
    public static final String POWER_ID = makeID(FreedomPower.class.getSimpleName());

    public FreedomPower(AbstractCreature owner) {
        super(POWER_ID, PowerType.BUFF, false, owner, -1);
    }

    //freeToPlayOnce is what stops a card spending energy, X cards included. onPlayCard runs before the card is used.
    @Override
    public void onPlayCard(AbstractCard card, AbstractMonster m) {
        card.freeToPlayOnce = true;
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0];
    }

    //freeToPlay() is what lets a card be played without enough energy (same check Free Attack Power uses).
    @SpirePatch(clz = AbstractCard.class, method = "freeToPlay")
    public static class AllFree {
        @SpirePostfixPatch
        public static boolean Postfix(boolean result, AbstractCard card) {
            if (result || AbstractDungeon.player == null || AbstractDungeon.currMapNode == null) return result;
            AbstractRoom room = AbstractDungeon.getCurrRoom();
            return room != null && room.phase == AbstractRoom.RoomPhase.COMBAT && AbstractDungeon.player.hasPower(POWER_ID);
        }
    }
}
