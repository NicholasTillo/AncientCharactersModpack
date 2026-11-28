package basicmod.powers;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageRandomEnemyAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import static basicmod.BasicMod.makeID;

public class BuriedAlivePower extends BasePower {
    public static final String POWER_ID = makeID(BuriedAlivePower.class.getSimpleName());

    public BuriedAlivePower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    //Same damage type as Juggernaut.
    public void onCardAddedToDiscard() {
        flash();
        addToBot(new DamageRandomEnemyAction(new DamageInfo(owner, amount, DamageInfo.DamageType.THORNS), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }

    //Every way into the discard pile (played, discarded, end of turn, milled, created there) ends in addToTop.
    @SpirePatch(clz = CardGroup.class, method = "addToTop")
    public static class OnDiscardPileAdd {
        @SpirePostfixPatch
        public static void Postfix(CardGroup group, AbstractCard c) {
            if (group.type != CardGroup.CardGroupType.DISCARD_PILE) return;
            if (AbstractDungeon.player == null || group != AbstractDungeon.player.discardPile) return;
            if (AbstractDungeon.getCurrRoom() == null || AbstractDungeon.getCurrRoom().phase != AbstractRoom.RoomPhase.COMBAT) return;
            BuriedAlivePower pow = (BuriedAlivePower) AbstractDungeon.player.getPower(POWER_ID);
            if (pow != null) pow.onCardAddedToDiscard();
        }
    }
}
