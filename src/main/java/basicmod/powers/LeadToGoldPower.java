package basicmod.powers;

import basicmod.actions.Hoarder.MakeScrapAction;
import com.megacrit.cardcrawl.actions.common.ExhaustSpecificCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static basicmod.BasicMod.makeID;

public class LeadToGoldPower extends BasePower {
    public static final String POWER_ID = makeID(LeadToGoldPower.class.getSimpleName());

    public LeadToGoldPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public void onCardDraw(AbstractCard card) {
        if (card.type != AbstractCard.CardType.STATUS) return;
        flash();
        addToBot(new ExhaustSpecificCardAction(card, AbstractDungeon.player.hand));
        addToBot(new MakeScrapAction(amount));
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
