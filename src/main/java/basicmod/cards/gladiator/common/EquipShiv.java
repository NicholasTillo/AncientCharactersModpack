package basicmod.cards.gladiator.common;

import basicmod.cards.gladiator.EquipCard;
import basicmod.cards.gladiator.Weapon;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;

public class EquipShiv extends EquipCard {
    public static final String ID = makeID(EquipShiv.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            0
    );

    public EquipShiv() {
        super(ID, info, Weapon.SHIV);
    }
}
