package basicmod.cards.hoarder.common;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DiscardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class DropTail extends BaseCard {
    public static final String ID = makeID(DropTail.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            1
    );
    private static final int BLOCK = 4;
    private static final int UPG_BLOCK = 2;

    public DropTail() {
        super(ID, info);
        setBlock(BLOCK, UPG_BLOCK);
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
                //addToTop runs last-queued first: discard, then Block.
                addToTop(new GainBlockAction(p, p, block * count));
                addToTop(new DiscardAction(p, p, count, true));
            }
        });
    }
}
