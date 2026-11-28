package basicmod.cards.gladiator.rare;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.powers.ToTheWinnerPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class ToTheWinner extends BaseCard {
    public static final String ID = makeID(ToTheWinner.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            1
    );
    private static final int GOLD = 30;
    private static final int UPG_GOLD = 10;

    public ToTheWinner() {
        super(ID, info);
        setMagic(GOLD, UPG_GOLD);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new ToTheWinnerPower(p, magicNumber), magicNumber));
    }
}
