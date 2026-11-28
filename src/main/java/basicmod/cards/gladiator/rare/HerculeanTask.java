package basicmod.cards.gladiator.rare;

import basicmod.cards.BaseCard;
import basicmod.cards.gladiator.special.Freedom;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.relics.ChemicalX;
import com.megacrit.cardcrawl.ui.panels.EnergyPanel;

//X cost: add the energy paid (Chemical X counts) to this card's counter. At 12, it becomes Freedom in your hand.
//The counter only lasts this combat (it lives on the combat copy, never the deck card).
public class HerculeanTask extends BaseCard {
    public static final String ID = makeID(HerculeanTask.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.SELF,
            -1 //X
    );
    private static final int GOAL = 12;

    public HerculeanTask() {
        super(ID, info);
        setMagic(0); //the counter, shown on the card
        cardsToPreview = new Freedom();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int x = energyOnUse;
        if (p.hasRelic(ChemicalX.ID)) {
            x += 2;
            p.getRelic(ChemicalX.ID).flash();
        }
        if (upgraded) x++;
        baseMagicNumber += x;
        magicNumber = baseMagicNumber;
        if (baseMagicNumber >= GOAL) {
            purgeOnUse = true; //this copy is gone for the combat; the deck card is untouched
            addToBot(new MakeTempCardInHandAction(new Freedom(), 1));
        }
        //X cards spend the energy themselves.
        if (!freeToPlayOnce) p.energy.use(EnergyPanel.totalCount);
    }
}
