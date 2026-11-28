package basicmod.powers;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.core.AbstractCreature;

import static basicmod.BasicMod.makeID;

//Like Poison, but it never ticks down: lose HP equal to Bleed at the start of each turn.
//ponytail: ignores Block like Poison; switch to a THORNS DamageAction if Block should stop it.
public class BleedPower extends BasePower {
    public static final String POWER_ID = makeID(BleedPower.class.getSimpleName());

    public BleedPower(AbstractCreature owner, AbstractCreature source, int amount) {
        super(POWER_ID, PowerType.DEBUFF, false, owner, source, amount);
    }

    @Override
    public void atStartOfTurn() {
        flashWithoutSound();
        addToBot(new LoseHPAction(owner, source, amount, AbstractGameAction.AttackEffect.POISON));
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
