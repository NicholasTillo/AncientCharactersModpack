package basicmod.cards.gladiator.special;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.powers.FreedomPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//Made by Herculean Task.
public class Freedom extends BaseCard {
    public static final String ID = makeID(Freedom.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.SPECIAL,
            CardTarget.SELF,
            0
    );

    public Freedom() {
        super(ID, info);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (!p.hasPower(FreedomPower.POWER_ID))
            addToBot(new ApplyPowerAction(p, p, new FreedomPower(p)));
    }
}
