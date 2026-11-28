package basicmod.powers;

import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import java.util.ArrayList;

import static basicmod.BasicMod.makeID;

//Your next Attack costs less (amount = how much less). Lasts until you play an Attack, across turns.
//Attacks in hand show the lower cost; when one is played, the others go back to normal.
public class HewPower extends BasePower {
    public static final String POWER_ID = makeID(HewPower.class.getSimpleName());

    private final ArrayList<AbstractCard> discounted = new ArrayList<>();

    public HewPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    private void discount(AbstractCard c) {
        if (c.type != AbstractCard.CardType.ATTACK || c.cost <= 0 || discounted.contains(c)) return;
        c.setCostForTurn(c.costForTurn - amount);
        discounted.add(c);
    }

    private void discountHand() {
        for (AbstractCard c : AbstractDungeon.player.hand.group) discount(c);
    }

    private void undoAll(AbstractCard except) {
        for (AbstractCard c : discounted)
            if (c != except && AbstractDungeon.player.hand.contains(c))
                c.setCostForTurn(Math.min(c.cost, c.costForTurn + amount));
        discounted.clear();
    }

    @Override
    public void onInitialApplication() {
        discountHand();
    }

    @Override
    public void stackPower(int stackAmount) {
        undoAll(null);
        super.stackPower(stackAmount);
        discountHand();
    }

    @Override
    public void onCardDraw(AbstractCard card) {
        discount(card);
    }

    //Cards discarded at end of turn lose their discount, so give it again to whatever is in hand now.
    @Override
    public void atStartOfTurnPostDraw() {
        discounted.removeIf(c -> !AbstractDungeon.player.hand.contains(c) || c.costForTurn >= c.cost);
        discountHand();
    }

    @Override
    public void onUseCard(AbstractCard card, UseCardAction action) {
        if (card.type != AbstractCard.CardType.ATTACK) return;
        undoAll(card);
        addToTop(new RemoveSpecificPowerAction(owner, owner, this));
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
