package basicmod.cards.hoarder.common;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.powers.AmplifyPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class Amplify extends BaseCard {
    public static final String ID = makeID(Amplify.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            1
    );

    public Amplify() {
        super(ID, info);
        setExhaust(true);
        setCostUpgrade(0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new AmplifyPower(p, 1), 1));
    }
}
