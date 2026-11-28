package basicmod.cards.gladiator.uncommon;

import basicmod.cards.gladiator.EquipCard;
import basicmod.cards.gladiator.Weapon;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;

public class Chains extends EquipCard {
    public static final String ID = makeID(Chains.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1
    );

    public Chains() {
        super(ID, info, Weapon.CHAINS);
    }
}
