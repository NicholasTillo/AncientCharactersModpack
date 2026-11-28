package basicmod.cards.hoarder.uncommon;

import basicmod.actions.Hoarder.MakeScrapAction;
import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.DiscardAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class Trash extends BaseCard {
    public static final String ID = makeID(Trash.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            0
    );
    private static final int DISCARD = 2;
    private static final int SCRAP = 1;
    private static final int UPG_SCRAP = 1;

    public Trash() {
        super(ID, info);
        setMagic(SCRAP, UPG_SCRAP);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DiscardAction(p, p, DISCARD, false));
        addToBot(new MakeScrapAction(magicNumber));
    }
}
