package basicmod.powers;

import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;

import static basicmod.BasicMod.makeID;

//Doubles the Block of the next card played. Each stack covers one card.
public class AmplifyPower extends BasePower {
    public static final String POWER_ID = makeID(AmplifyPower.class.getSimpleName());

    public AmplifyPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public float modifyBlock(float blockAmount) {
        return blockAmount * 2;
    }

    //Used up by the next card played, whether or not it gives Block.
    @Override
    public void onUseCard(AbstractCard card, UseCardAction action) {
        addToBot(new ReducePowerAction(owner, owner, this, 1));
    }

    @Override
    public void updateDescription() {
        description = amount == 1 ? DESCRIPTIONS[0] : DESCRIPTIONS[1] + amount + DESCRIPTIONS[2];
    }
}
