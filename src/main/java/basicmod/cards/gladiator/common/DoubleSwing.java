package basicmod.cards.gladiator.common;

import basicmod.actions.Gladiator.WeaponSwing;
import basicmod.cards.BaseCard;
import basicmod.cards.gladiator.Weapon;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class DoubleSwing extends BaseCard {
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
        Weapon weapon = Weapon.current(p);
        for (int i = 0; i < magicNumber; i++)
            addToBot(new WeaponSwing(p, null, weapon, upgraded, false)); // null target = random enemy
    }
}
