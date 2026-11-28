package basicmod.cards.gladiator.common;

import basicmod.cards.gladiator.Weapon;
import basicmod.cards.gladiator.WeaponStrikeCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class TipTap extends WeaponStrikeCard {
    public static final String ID = makeID(TipTap.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            1
    );

    public TipTap() {
        super(ID, info);
    }

    //Half the weapon's damage, rounded down.
    @Override
    protected int weaponDamage(Weapon w, boolean upgraded) {
        return w.damage(upgraded) / 2;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        weaponStrike(m);
        weaponStrike(m);
    }
}
