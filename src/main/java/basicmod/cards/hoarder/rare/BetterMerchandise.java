package basicmod.cards.hoarder.rare;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.powers.BetterMerchandisePower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class BetterMerchandise extends BaseCard {
    public static final String ID = makeID(BetterMerchandise.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            3
    );

    public BetterMerchandise() {
        super(ID, info);
        setCostUpgrade(2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (!p.hasPower(BetterMerchandisePower.POWER_ID))
            addToBot(new ApplyPowerAction(p, p, new BetterMerchandisePower(p)));
    }
}
