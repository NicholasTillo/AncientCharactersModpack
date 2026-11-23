package basicmod.cards.gladiator.basic;

import basicmod.actions.Gladiator.WeaponSwing;
import basicmod.cards.BaseCard;
import basicmod.cards.gladiator.Weapon;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class EquipShieldAndMace extends BaseCard {
    public static final String ID = makeID(EquipShieldAndMace.class.getSimpleName());
    private static final Weapon WEAPON = Weapon.SHIELD_AND_MACE;
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.BASIC,
            CardTarget.ENEMY,
            1
    );

    public EquipShieldAndMace() {
        super(ID, info);
        setDamage(WEAPON.baseDamage, Weapon.UPGRADE_DAMAGE); // only for the number shown on the card
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        Weapon.equip(p, WEAPON);
        addToBot(new WeaponSwing(p, m, WEAPON, upgraded));
    }
}
