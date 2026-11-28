package basicmod.powers;

import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static basicmod.BasicMod.makeID;

//Block gained from cards and attack damage are multiplied by amount (2, or 4 from an upgraded Mecha Form),
//and at the start of each turn draw until you have 10 cards. Multiplying happens last, after Strength, Dexterity, Weak etc.
//Another copy doesn't multiply again: the bigger multiplier is kept.
public class MechaFormPower extends BasePower {
    public static final String POWER_ID = makeID(MechaFormPower.class.getSimpleName());
    private static final int HAND_TARGET = 10;

    public MechaFormPower(AbstractCreature owner, int multiplier) {
        super(POWER_ID, PowerType.BUFF, false, owner, multiplier);
    }

    @Override
    public void stackPower(int stackAmount) {
        fontScale = 8f;
        amount = Math.max(amount, stackAmount);
        updateDescription();
    }

    @Override
    public float modifyBlockLast(float blockAmount) {
        return blockAmount * amount;
    }

    @Override
    public float atDamageFinalGive(float damage, DamageInfo.DamageType type) {
        return type == DamageInfo.DamageType.NORMAL ? damage * amount : damage;
    }

    @Override
    public void atStartOfTurnPostDraw() {
        int missing = HAND_TARGET - AbstractDungeon.player.hand.size();
        if (missing > 0) {
            flash();
            addToBot(new DrawCardAction(owner, missing));
        }
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
