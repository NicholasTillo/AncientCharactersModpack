package basicmod.cards.hoarder.rare;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.powers.SuperLizardPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;

public class SuperLizard extends BaseCard {
    public static final String ID = makeID(SuperLizard.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            2
    );

    public SuperLizard() {
        super(ID, info);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        //ponytail: once any upgraded copy is played, every stack plays upgraded Lizards.
        AbstractPower existing = p.getPower(SuperLizardPower.POWER_ID);
        if (upgraded && existing instanceof SuperLizardPower) ((SuperLizardPower) existing).setUpgraded();
        addToBot(new ApplyPowerAction(p, p, new SuperLizardPower(p, 1, upgraded), 1));
    }
}
