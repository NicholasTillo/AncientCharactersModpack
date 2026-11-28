package basicmod.powers;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;

import static basicmod.BasicMod.makeID;

//Whenever you play a card that costs 2 or more, gain Block. X cards count if 2 or more energy was spent.
public class HelmetPower extends BasePower {
    public static final String POWER_ID = makeID(HelmetPower.class.getSimpleName());

    public HelmetPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public void onUseCard(AbstractCard card, UseCardAction action) {
        boolean costly = card.cost == -1 ? card.energyOnUse >= 2 : card.costForTurn >= 2 && !card.freeToPlayOnce;
        if (costly) {
            flash();
            addToBot(new GainBlockAction(owner, owner, amount));
        }
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
