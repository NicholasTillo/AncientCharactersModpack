package basicmod.powers;

import basicmod.cards.gladiator.Weapon;

//Powers that react to a weapon swap. Called by EquipWeaponAction whenever the weapon changes,
//including picking one up while unarmed and dropping one.
public interface OnWeaponSwap {
    void onWeaponSwap(Weapon from, Weapon to);
}
