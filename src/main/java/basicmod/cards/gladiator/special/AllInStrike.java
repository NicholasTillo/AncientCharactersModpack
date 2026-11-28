package basicmod.cards.gladiator.special;

import basicmod.cards.gladiator.WeaponStrikeCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//The Strike All In makes. Its own card because adding a card to hand copies it, and copies lose
//Retain and Exhaust set from outside. All In makes it free for the turn it arrives.
public class AllInStrike extends WeaponStrikeCard {
    public static final String ID = makeID(AllInStrike.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.SPECIAL,
            CardTarget.ENEMY,
            1
    );

    public AllInStrike() {
        super(ID, info);
        setSelfRetain(true);
        setExhaust(true);
        tags.add(CardTags.STRIKE);
    }

    //Free only the turn it arrives: kept past the end of turn, it goes back to its normal cost.
    @Override
    public void onRetained() {
        costForTurn = cost;
        isCostModifiedForTurn = false;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        weaponStrike(m);
    }
}
