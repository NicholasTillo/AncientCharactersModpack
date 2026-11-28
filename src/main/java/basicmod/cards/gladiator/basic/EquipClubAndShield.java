package basicmod.cards.gladiator.basic;

import basicmod.cards.gladiator.EquipCard;
import basicmod.cards.gladiator.Weapon;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;

public class EquipClubAndShield extends EquipCard {
    public static final String ID = makeID(EquipClubAndShield.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.BASIC,
            CardTarget.ENEMY,
            1
    );

    public EquipClubAndShield() {
        super(ID, info, Weapon.CLUB_AND_SHIELD);
    }
}
