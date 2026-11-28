package basicmod.cards.gladiator.rare;

import basicmod.cards.BaseCard;
import basicmod.cards.gladiator.special.AllInStrike;
import basicmod.character.TheGladiator;
import basicmod.powers.AllInPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;

public class AllIn extends BaseCard {
    public static final String ID = makeID(AllIn.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            2
    );

    public AllIn() {
        super(ID, info);
        cardsToPreview = new AllInStrike();
    }

    @Override
    public void upgrade() {
        super.upgrade();
        cardsToPreview.upgrade();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        AbstractPower existing = p.getPower(AllInPower.POWER_ID);
        if (upgraded && existing instanceof AllInPower) ((AllInPower) existing).setUpgraded();
        addToBot(new ApplyPowerAction(p, p, new AllInPower(p, 1, upgraded), 1));
    }
}
