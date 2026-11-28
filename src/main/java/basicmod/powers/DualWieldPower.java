package basicmod.powers;

import com.megacrit.cardcrawl.core.AbstractCreature;

import static basicmod.BasicMod.makeID;

//You can hold two weapons. Weapon Strikes hit once with each, and an empty hand punches.
//EquipWeaponAction and Weapon.striking check for this power. Extra copies do nothing.
public class DualWieldPower extends BasePower {
    public static final String POWER_ID = makeID(DualWieldPower.class.getSimpleName());

    public DualWieldPower(AbstractCreature owner) {
        super(POWER_ID, PowerType.BUFF, false, owner, -1);
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0];
    }
}
