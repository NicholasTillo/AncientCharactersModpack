package basicmod.cards.gladiator;

import basicmod.actions.Gladiator.EquipWeaponAction;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.util.Collections;
import java.util.List;

//Equip a weapon, then Weapon Strike with it. The card shows that weapon's values whatever is equipped now:
//!D! is its damage, !M! its effect amount (Vulnerable, Block, ...).
public abstract class EquipCard extends WeaponStrikeCard {
    private final Weapon equips;

    public EquipCard(String id, CardStats info, Weapon equips) {
        super(id, info);
        this.equips = equips;
        int base = equips.damage(false);
        setDamage(base, equips.damage(true) - base);
        if (equips.magic(false) > 0 || equips.magic(true) > 0)
            setMagic(equips.magic(false), equips.magic(true) - equips.magic(false));
    }

    @Override
    protected Weapon shownWeapon() {
        return equips;
    }

    @Override
    protected List<Weapon> tooltipWeapons() {
        return Collections.singletonList(equips);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new EquipWeaponAction(p, equips));
        weaponStrike(m);
    }
}
