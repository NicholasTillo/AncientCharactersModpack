package basicmod.powers;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.core.AbstractCreature;

import static basicmod.BasicMod.makeID;

//Triggered by ReturnToHandAction.returnCard, so any card effect that returns from the discard pile counts.
//Shuffling the discard pile into the draw pile does not.
public class GainBlockPower extends BasePower {
    public static final String POWER_ID = makeID(GainBlockPower.class.getSimpleName());

    public GainBlockPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    public void onCardRemovedFromDiscard() {
        flash();
        addToBot(new GainBlockAction(owner, owner, amount));
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
