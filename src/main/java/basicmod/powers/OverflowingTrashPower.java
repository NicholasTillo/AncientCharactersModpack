package basicmod.powers;

import basicmod.actions.Hoarder.MillAction;
import com.megacrit.cardcrawl.core.AbstractCreature;

import static basicmod.BasicMod.makeID;

public class OverflowingTrashPower extends BasePower {
    public static final String POWER_ID = makeID(OverflowingTrashPower.class.getSimpleName());

    public OverflowingTrashPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public void atStartOfTurn() {
        flash();
        addToBot(new MillAction(amount));
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
