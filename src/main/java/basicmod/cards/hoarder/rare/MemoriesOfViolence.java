package basicmod.cards.hoarder.rare;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.powers.MemoriesOfViolencePower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class MemoriesOfViolence extends BaseCard {
    public static final String ID = makeID(MemoriesOfViolence.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            2
    );

    public MemoriesOfViolence() {
        super(ID, info);
        setCostUpgrade(1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (!p.hasPower(MemoriesOfViolencePower.POWER_ID))
            addToBot(new ApplyPowerAction(p, p, new MemoriesOfViolencePower(p)));
    }
}
