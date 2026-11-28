package basicmod.powers;

import basicmod.cards.gladiator.special.AllInStrike;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;

import static basicmod.BasicMod.makeID;

//At the start of your turn, add a Strike to your hand (once per stack). It has Retain and Exhaust,
//and costs 0 on the turn it arrives.
public class AllInPower extends BasePower {
    public static final String POWER_ID = makeID(AllInPower.class.getSimpleName());

    private boolean upgraded;

    public AllInPower(AbstractCreature owner, int amount, boolean upgraded) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
        this.upgraded = upgraded;
        updateDescription();
    }

    //ponytail: once any upgraded copy is played, every stack makes upgraded Strikes.
    public void setUpgraded() {
        upgraded = true;
        updateDescription();
    }

    @Override
    public void atStartOfTurn() {
        flash();
        for (int i = 0; i < amount; i++) {
            AbstractCard c = new AllInStrike();
            if (upgraded) c.upgrade();
            c.setCostForTurn(0); //the copy put in hand keeps this
            addToBot(new MakeTempCardInHandAction(c, 1));
        }
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + (upgraded ? DESCRIPTIONS[2] : DESCRIPTIONS[1]);
    }
}
