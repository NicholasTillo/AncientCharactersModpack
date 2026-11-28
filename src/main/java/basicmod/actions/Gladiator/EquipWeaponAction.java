package basicmod.actions.Gladiator;

import basicmod.cards.gladiator.Weapon;
import basicmod.powers.DualWieldPower;
import basicmod.powers.OnWeaponSwap;
import basicmod.powers.WeaponPower;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import java.util.ArrayList;

//Equip a weapon. You hold one (two with Dual Wield Form); equipping past that replaces the oldest.
//Weapon.NONE drops everything. breakWeapon() drops just one weapon (the Glass Cannon breaking).
public class EquipWeaponAction extends AbstractGameAction {
    private final Weapon weapon;
    private final boolean removeOnly;

    //When the last swap happened, for "if you swapped weapons this turn".
    private static AbstractRoom lastSwapRoom;
    private static int lastSwapTurn;

    public EquipWeaponAction(AbstractCreature owner, Weapon weapon) {
        this(owner, weapon, false);
    }

    private EquipWeaponAction(AbstractCreature owner, Weapon weapon, boolean removeOnly) {
        this.target = owner;
        this.weapon = weapon;
        this.removeOnly = removeOnly;
    }

    public static EquipWeaponAction breakWeapon(AbstractCreature owner, Weapon weapon) {
        return new EquipWeaponAction(owner, weapon, true);
    }

    //Any change counts: a new weapon, picking one up while unarmed, or dropping one. Re-equipping a held weapon doesn't.
    public static boolean swappedThisTurn() {
        return lastSwapRoom == AbstractDungeon.getCurrRoom() && lastSwapTurn == AbstractDungeon.actionManager.turn;
    }

    @Override
    public void update() {
        isDone = true;
        AbstractPower pow = target.getPower(WeaponPower.POWER_ID);
        WeaponPower wp = pow instanceof WeaponPower ? (WeaponPower) pow : null;
        ArrayList<Weapon> before = wp == null ? new ArrayList<>() : new ArrayList<>(wp.held);
        ArrayList<Weapon> after = new ArrayList<>(before);

        if (removeOnly) {
            after.remove(weapon);
        } else if (weapon == Weapon.NONE) {
            after.clear();
        } else if (!after.contains(weapon)) {
            after.add(weapon);
            int hands = target.hasPower(DualWieldPower.POWER_ID) ? 2 : 1;
            while (after.size() > hands) after.remove(0); //oldest goes
        }
        if (after.equals(before)) return;

        Weapon from = Weapon.current(target);
        Weapon to = after.isEmpty() ? Weapon.NONE : after.get(after.size() - 1);
        lastSwapRoom = AbstractDungeon.getCurrRoom();
        lastSwapTurn = AbstractDungeon.actionManager.turn;

        if (after.isEmpty()) {
            if (wp != null) addToTop(new RemoveSpecificPowerAction(target, target, wp));
        } else if (wp != null) {
            wp.held.clear();
            wp.held.addAll(after);
            wp.changed();
        } else {
            WeaponPower fresh = new WeaponPower(target, after.get(0));
            fresh.held.clear();
            fresh.held.addAll(after);
            fresh.updateDescription();
            addToTop(new ApplyPowerAction(target, target, fresh));
        }

        for (AbstractPower p : new ArrayList<>(target.powers))
            if (p instanceof OnWeaponSwap) ((OnWeaponSwap) p).onWeaponSwap(from, to);
    }
}
