package basicmod.cards.gladiator.rare;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.powers.DualWieldPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class DualWieldForm extends BaseCard {
    public static final String ID = makeID(DualWieldForm.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            3
    );

    public DualWieldForm() {
        super(ID, info);
        setCostUpgrade(2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (!p.hasPower(DualWieldPower.POWER_ID))
            addToBot(new ApplyPowerAction(p, p, new DualWieldPower(p)));
    }
}
