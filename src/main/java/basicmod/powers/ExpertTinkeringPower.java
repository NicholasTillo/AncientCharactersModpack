package basicmod.powers;

import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.AbstractPower;

import static basicmod.BasicMod.makeID;

//Cards crafted from Scrap are 50% more effective per stack. CraftedCard reads this.
public class ExpertTinkeringPower extends BasePower {
    public static final String POWER_ID = makeID(ExpertTinkeringPower.class.getSimpleName());

    public ExpertTinkeringPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    public static int stacks(AbstractCreature owner) {
        AbstractPower p = owner.getPower(POWER_ID);
        return p == null ? 0 : p.amount;
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + (amount * 50) + DESCRIPTIONS[1];
    }
}
