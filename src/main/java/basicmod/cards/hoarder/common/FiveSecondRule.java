package basicmod.cards.hoarder.common;

import basicmod.actions.Hoarder.ReturnToHandAction;
import basicmod.cards.BaseCard;
import basicmod.actions.Hoarder.MakeScrapAction;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class FiveSecondRule extends BaseCard {
    public static final String ID = makeID(FiveSecondRule.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.NONE,
            0
    );

    public FiveSecondRule() {
        super(ID, info);
        setSelfRetain(false, true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        //Wrapped in an action so the top of the discard pile is read when this resolves, not when the card is played.
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                if (!p.discardPile.isEmpty())
                    ReturnToHandAction.returnCard(p.discardPile.getTopCard());
            }
        });
        //Becomes a Scrap: this card is removed for the rest of combat and a Scrap takes its place in the discard pile.
        purgeOnUse = true;
        addToBot(new MakeScrapAction(1, CardGroup.CardGroupType.DISCARD_PILE));
    }
}
