package basicmod.cards.gladiator.common;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.relics.ChemicalX;
import com.megacrit.cardcrawl.ui.panels.EnergyPanel;

//X cost: gain X Strength (X+1 upgraded).
public class Train extends BaseCard {
    public static final String ID = makeID(Train.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            -1 //X
    );

    public Train() {
        super(ID, info);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int x = energyOnUse;
        if (p.hasRelic(ChemicalX.ID)) {
            x += 2;
            p.getRelic(ChemicalX.ID).flash();
        }
        if (upgraded) x++;
        if (x > 0) addToBot(new ApplyPowerAction(p, p, new StrengthPower(p, x), x));
        //X cards spend the energy themselves.
        if (!freeToPlayOnce) p.energy.use(EnergyPanel.totalCount);
    }
}
