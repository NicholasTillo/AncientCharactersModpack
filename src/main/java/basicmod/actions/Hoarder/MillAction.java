package basicmod.actions.Hoarder;

import basicmod.cards.hoarder.OnMilled;
import basicmod.powers.ToxicScrapsPower;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.AbstractPower;

//Mill: put the top cards of your draw pile into your discard pile.
public class MillAction extends AbstractGameAction {
    public MillAction(int amount) {
        this.amount = amount;
    }

    @Override
    public void update() {
        isDone = true;
        AbstractPlayer p = AbstractDungeon.player;
        for (int i = 0; i < amount && !p.drawPile.isEmpty(); i++) {
            AbstractCard c = p.drawPile.getTopCard();
            p.drawPile.moveToDiscardPile(c);
            if (c instanceof OnMilled)
                ((OnMilled) c).onMilled();
            AbstractPower pow = p.getPower(ToxicScrapsPower.POWER_ID);
            if (pow instanceof ToxicScrapsPower)
                ((ToxicScrapsPower) pow).onCardMilled();
        }
    }
}
