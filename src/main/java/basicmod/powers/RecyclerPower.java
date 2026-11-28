package basicmod.powers;

import basicmod.actions.Hoarder.ReturnToHandAction;
import com.megacrit.cardcrawl.core.AbstractCreature;

import static basicmod.BasicMod.makeID;

public class RecyclerPower extends BasePower {
    public static final String POWER_ID = makeID(RecyclerPower.class.getSimpleName());

    public RecyclerPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public void atStartOfTurnPostDraw() {
        flash();
        addToBot(new ReturnToHandAction(amount, true));
    }

    @Override
    public void updateDescription() {
        description = amount == 1 ? DESCRIPTIONS[0] : DESCRIPTIONS[1] + amount + DESCRIPTIONS[2];
    }
}
