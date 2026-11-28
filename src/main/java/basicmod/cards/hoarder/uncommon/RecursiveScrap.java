package basicmod.cards.hoarder.uncommon;

import basicmod.actions.Hoarder.MakeScrapAction;
import basicmod.cards.BaseCard;
import basicmod.cards.hoarder.OnReturnToHand;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class RecursiveScrap extends BaseCard implements OnReturnToHand {
    public static final String ID = makeID(RecursiveScrap.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public RecursiveScrap() {
        super(ID, info);
        setCostUpgrade(0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new MakeScrapAction(1, CardGroup.CardGroupType.DISCARD_PILE));
    }

    @Override
    public void onReturnToHand() {
        addToBot(new MakeScrapAction(1));
    }
}
