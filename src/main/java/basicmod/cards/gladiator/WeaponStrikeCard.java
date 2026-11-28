package basicmod.cards.gladiator;

import basicmod.actions.Gladiator.WeaponSwing;
import basicmod.cards.BaseCard;
import basemod.helpers.TooltipInfo;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//A card that Weapon Strikes. Its !D! is the equipped weapon's damage, so the number on the card
//follows the weapon and includes Strength, Vulnerable etc. like any attack (same trick as Perfected Strike).
public abstract class WeaponStrikeCard extends BaseCard {
    private Weapon forced; //set while working out one hand's damage

    public WeaponStrikeCard(String id, CardStats info) {
        super(id, info);
        //Outside combat there is no weapon, so show the Sword, which every combat starts with.
        int base = weaponDamage(Weapon.SWORD, false);
        setDamage(base, weaponDamage(Weapon.SWORD, true) - base);
    }

    //The weapon whose damage the card shows. Equip cards override this to show their own weapon.
    protected Weapon shownWeapon() {
        return inCombat() ? Weapon.current(AbstractDungeon.player) : Weapon.SWORD;
    }

    public final Weapon weapon() {
        return forced != null ? forced : shownWeapon();
    }

    //Final damage of this card striking m with weapon w.
    public int damageWith(Weapon w, AbstractMonster m) {
        forced = w;
        calculateCardDamage(m);
        forced = null;
        return damage;
    }

    //Damage before Strength etc. Override for cards like Tip Tap that change it.
    protected int weaponDamage(Weapon w, boolean upgraded) {
        return w.damage(upgraded);
    }

    private static boolean inCombat() {
        return AbstractDungeon.player != null && AbstractDungeon.currMapNode != null && AbstractDungeon.getCurrRoom() != null
                && AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT;
    }

    @Override
    public void applyPowers() {
        baseDamage = weaponDamage(weapon(), upgraded);
        super.applyPowers();
    }

    @Override
    public void calculateCardDamage(AbstractMonster m) {
        baseDamage = weaponDamage(weapon(), upgraded);
        super.calculateCardDamage(m);
    }

    //The weapons shown in this card's tooltip: what a Weapon Strike would hit with right now
    //(both hands with Dual Wield Form). Outside combat, the Sword. Equip cards show the weapon they equip.
    protected List<Weapon> tooltipWeapons() {
        return inCombat() ? Weapon.striking(AbstractDungeon.player) : Collections.singletonList(Weapon.SWORD);
    }

    //One extra tooltip per weapon, e.g. "Club & Shield: Deal 3 damage. Gain 3 Block." Upgraded cards show upgraded values.
    @Override
    public List<TooltipInfo> getCustomTooltips() {
        List<TooltipInfo> tips = new ArrayList<>();
        List<TooltipInfo> base = super.getCustomTooltips();
        if (base != null) tips.addAll(base);
        for (Weapon w : tooltipWeapons())
            tips.add(new TooltipInfo(w.displayName(), w.describe(weaponDamage(w, upgraded), w.magic(upgraded))));
        return tips;
    }

    //Queue one Weapon Strike. A null target hits a random enemy.
    protected void weaponStrike(AbstractMonster m) {
        addToBot(new WeaponSwing(this, m));
    }
}
