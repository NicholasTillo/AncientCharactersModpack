package basicmod.actions.Hoarder;

import basemod.BaseMod;
import basicmod.cards.hoarder.OnReturnToHand;
import basicmod.powers.GainBlockPower;
import com.evacipated.cardcrawl.mod.stslib.actions.common.SelectCardsAction;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.AbstractPower;

//Choose cards from the discard pile and put them into your hand.
public class ReturnToHandAction extends AbstractGameAction {
    private final boolean optional;

    public ReturnToHandAction(int amount) {
        this(amount, false);
    }

    //optional lets the player pick fewer cards, including none.
    public ReturnToHandAction(int amount, boolean optional) {
        this.amount = amount;
        this.optional = optional;
    }

    @Override
    public void update() {
        isDone = true;
        //The discard pile is read here, not when the card is played, so cards milled earlier in the same play can be picked.
        AbstractPlayer p = AbstractDungeon.player;
        if (p.discardPile.isEmpty()) return;
        addToTop(new SelectCardsAction(p.discardPile.group, amount, "Choose a card to put into your hand.", optional, c -> true, cards -> {
            for (AbstractCard c : cards)
                returnCard(c);
        }));
    }

    //Moves one card from the discard pile to the hand and triggers return effects. Returns false if the hand was full.
    public static boolean returnCard(AbstractCard c) {
        AbstractPlayer p = AbstractDungeon.player;
        if (p.hand.size() >= BaseMod.MAX_HAND_SIZE) {
            p.createHandIsFullDialog();
            return false;
        }
        p.discardPile.moveToHand(c, p.discardPile);
        if (c instanceof OnReturnToHand)
            ((OnReturnToHand) c).onReturnToHand();
        AbstractPower pow = p.getPower(GainBlockPower.POWER_ID);
        if (pow instanceof GainBlockPower)
            ((GainBlockPower) pow).onCardRemovedFromDiscard();
        return true;
    }
}
