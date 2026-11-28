package basicmod.cards.hoarder.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class DrawMany extends BaseCard {
    public static final String ID = makeID(DrawMany.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );
    private static final int DRAW = 2;
    private static final int UPG_DRAW = 1;

    public DrawMany() {
        super(ID, info);
        setMagic(DRAW, UPG_DRAW);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(drawChain(magicNumber));
    }

    //Draws, then draws 1 more for each 0-cost or Status card drawn, until a draw finds none.
    //Stops on its own once the draw and discard piles run out.
    private static AbstractGameAction drawChain(int amount) {
        return new DrawCardAction(amount, new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                int extra = 0;
                for (AbstractCard c : DrawCardAction.drawnCards)
                    if (c.costForTurn == 0 || c.type == AbstractCard.CardType.STATUS) extra++;
                if (extra > 0)
                    addToTop(drawChain(extra));
            }
        });
    }
}
