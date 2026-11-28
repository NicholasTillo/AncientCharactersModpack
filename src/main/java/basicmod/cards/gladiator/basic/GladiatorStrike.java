package basicmod.cards.gladiator.basic;

import basicmod.cards.gladiator.WeaponStrikeCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//Weapon Strike once. Damage comes from the equipped weapon (6, +3 upgraded, with the Sword).
public class GladiatorStrike extends WeaponStrikeCard {
    public static final String ID = makeID(GladiatorStrike.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.BASIC,
            CardTarget.ENEMY,
            1
    );

    public GladiatorStrike() {
        super(ID, info);
        tags.add(CardTags.STARTER_STRIKE);
        tags.add(CardTags.STRIKE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        weaponStrike(m);
    }
}
