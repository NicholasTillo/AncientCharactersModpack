package basicmod.powers;

import basicmod.cards.gladiator.Weapon;
import com.megacrit.cardcrawl.core.AbstractCreature;

import static basicmod.BasicMod.makeID;

//While unarmed, cards give extra Block, exactly like Dexterity. Picking up a weapon switches it off.
public class FleetFootworkPower extends BasePower {
    public static final String POWER_ID = makeID(FleetFootworkPower.class.getSimpleName());

    public FleetFootworkPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    //Same hook Dexterity uses.
    @Override
    public float modifyBlock(float blockAmount) {
        return Weapon.current(owner) == Weapon.NONE ? blockAmount + amount : blockAmount;
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
