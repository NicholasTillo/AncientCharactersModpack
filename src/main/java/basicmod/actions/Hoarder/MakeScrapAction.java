package basicmod.actions.Hoarder;

import basicmod.cards.hoarder.special.Scrap;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInDiscardAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInDrawPileAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.cards.CardGroup;

//Every Scrap should be made through this, so Scrap.madeThisCombat stays correct.
public class MakeScrapAction extends AbstractGameAction {
    private final CardGroup.CardGroupType where;

    public MakeScrapAction(int amount) {
        this(amount, CardGroup.CardGroupType.HAND);
    }

    //where is HAND, DISCARD_PILE or DRAW_PILE (shuffled in at a random spot).
    public MakeScrapAction(int amount, CardGroup.CardGroupType where) {
        this.amount = amount;
        this.where = where;
    }

    @Override
    public void update() {
        isDone = true;
        if (amount <= 0) return;
        Scrap.madeThisCombat += amount;
        switch (where) {
            case DISCARD_PILE:
                addToTop(new MakeTempCardInDiscardAction(new Scrap(), amount));
                break;
            case DRAW_PILE:
                addToTop(new MakeTempCardInDrawPileAction(new Scrap(), amount, true, true));
                break;
            default:
                addToTop(new MakeTempCardInHandAction(new Scrap(), amount));
        }
    }
}
