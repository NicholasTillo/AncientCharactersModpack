package basicmod.cards.hoarder.common;

import basicmod.actions.Hoarder.MillAction;
import basicmod.actions.Hoarder.ReturnToHandAction;
import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class GrabbyHand extends BaseCard {
    public static final String ID = makeID(GrabbyHand.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            0
    );
    private static final int MILL = 2;
    private static final int UPG_MILL = 1;

    public GrabbyHand() {
        super(ID, info);
        setMagic(MILL, UPG_MILL);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new MillAction(magicNumber));
        addToBot(new ReturnToHandAction(1));
    }
}
