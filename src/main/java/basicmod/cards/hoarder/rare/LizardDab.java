package basicmod.cards.hoarder.rare;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.AttackDamageRandomEnemyAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.relics.ChemicalX;
import com.megacrit.cardcrawl.ui.panels.EnergyPanel;

//The tiers stack: X 1+ Block, X 2+ also draw, X 3+ also damage.
public class LizardDab extends BaseCard {
    public static final String ID = makeID(LizardDab.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.ALL_ENEMY,
            -1 //X
    );
    private static final int BLOCK = 8;
    private static final int UPG_BLOCK = 3;
    private static final int DAMAGE = 8;
    private static final int UPG_DAMAGE = 3;

    public LizardDab() {
        super(ID, info);
        setBlock(BLOCK, UPG_BLOCK);
        setDamage(DAMAGE, UPG_DAMAGE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int x = energyOnUse;
        if (p.hasRelic(ChemicalX.ID)) {
            x += 2;
            p.getRelic(ChemicalX.ID).flash();
        }
        if (x >= 1)
            for (int i = 0; i < x; i++) addToBot(new GainBlockAction(p, p, block));
        if (x >= 2)
            addToBot(new DrawCardAction(x));
        if (x >= 3)
            for (int i = 0; i < x; i++) addToBot(new AttackDamageRandomEnemyAction(this, AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
        //X cards spend the energy themselves.
        if (!freeToPlayOnce) p.energy.use(EnergyPanel.totalCount);
    }
}
