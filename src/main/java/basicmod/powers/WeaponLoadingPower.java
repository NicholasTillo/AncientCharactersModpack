package basicmod.powers;

import basicmod.actions.Gladiator.EquipWeaponAction;
import basicmod.cards.gladiator.Weapon;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import java.util.ArrayList;
import java.util.Arrays;

import static basicmod.BasicMod.makeID;

//At the start of your turn, equip a random weapon (once per stack). It can roll the one you hold, which isn't a swap.
public class WeaponLoadingPower extends BasePower {
    public static final String POWER_ID = makeID(WeaponLoadingPower.class.getSimpleName());

    public WeaponLoadingPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public void atStartOfTurn() {
        ArrayList<Weapon> weapons = new ArrayList<>(Arrays.asList(Weapon.values()));
        weapons.remove(Weapon.NONE);
        flash();
        for (int i = 0; i < amount; i++)
            addToBot(new EquipWeaponAction(owner, weapons.get(AbstractDungeon.cardRandomRng.random(weapons.size() - 1))));
    }

    @Override
    public void updateDescription() {
        description = amount == 1 ? DESCRIPTIONS[0] : DESCRIPTIONS[1] + amount + DESCRIPTIONS[2];
    }
}
