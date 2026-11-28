package basicmod.cards.hoarder.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class Reuse extends BaseCard {
    public static final String ID = makeID(Reuse.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    //Cards put into the discard pile this turn: played, discarded or milled. Reset at the start of each turn.
    public static int putIntoDiscardThisTurn = 0;

    public Reuse() {
        super(ID, info);
        setCostUpgrade(0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        //Wrapped in an action so the count is read when this resolves, not when the card is played.
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                if (putIntoDiscardThisTurn > 0)
                    addToTop(new DrawCardAction(putIntoDiscardThisTurn));
            }
        });
    }

    //Played cards, discards and mills all go through moveToDiscardPile.
    @SpirePatch(clz = CardGroup.class, method = "moveToDiscardPile")
    public static class CountDiscards {
        @SpirePostfixPatch
        public static void Postfix(CardGroup group, AbstractCard c) {
            putIntoDiscardThisTurn++;
        }
    }

    @SpirePatch(clz = AbstractPlayer.class, method = "applyStartOfTurnRelics")
    public static class ResetEachTurn {
        @SpirePostfixPatch
        public static void Postfix(AbstractPlayer p) {
            putIntoDiscardThisTurn = 0;
        }
    }
}
