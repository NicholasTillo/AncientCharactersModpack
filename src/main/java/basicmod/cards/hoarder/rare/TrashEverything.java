package basicmod.cards.hoarder.rare;

import basicmod.actions.Hoarder.MakeScrapAction;
import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ExhaustSpecificCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.util.ArrayList;

public class TrashEverything extends BaseCard {
    public static final String ID = makeID(TrashEverything.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.NONE,
            2
    );

    public TrashEverything() {
        super(ID, info);
        setCostUpgrade(1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        //Wrapped in an action so the hand is counted when this resolves, not when the card is played.
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                int count = p.hand.size();
                if (count == 0) return;
                //addToTop runs last-queued first: exhausts, then the Scrap.
                addToTop(new MakeScrapAction(count));
                for (AbstractCard c : new ArrayList<>(p.hand.group))
                    addToTop(new ExhaustSpecificCardAction(c, p.hand));
            }
        });
    }
}
