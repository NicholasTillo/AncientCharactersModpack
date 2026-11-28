package basicmod.cards.hoarder.basic;

import basicmod.actions.Hoarder.ReturnToHandAction;
import basicmod.cards.BaseCard;
import basicmod.actions.Hoarder.MakeScrapAction;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class Dredge extends BaseCard {
    public static final String ID = makeID(Dredge.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.BASIC,
            CardTarget.SELF,
            1
    );

    public Dredge() {
        super(ID, info);
        setCostUpgrade(0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new MakeScrapAction(1));
        addToBot(new ReturnToHandAction(1));
    }
}
