package basicmod.cards.gladiator.common;

import basicmod.cards.gladiator.WeaponStrikeCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class DoubleSwing extends WeaponStrikeCard {
    public static final String ID = makeID(DoubleSwing.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ALL_ENEMY,
            2
    );

    public DoubleSwing() {
        super(ID, info);
        setMagic(3);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        for (int i = 0; i < magicNumber; i++)
            weaponStrike(null); //null target = random enemy
    }
}
