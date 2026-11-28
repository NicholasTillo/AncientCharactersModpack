package basicmod.cards.hoarder.uncommon;

import basicmod.actions.Hoarder.MakeScrapAction;
import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.RemoveAllBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class ScrapSteal extends BaseCard {
    public static final String ID = makeID(ScrapSteal.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            0
    );
    private static final int SCRAP = 1;
    private static final int UPG_SCRAP = 1;

    public ScrapSteal() {
        super(ID, info);
        setMagic(SCRAP, UPG_SCRAP);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new RemoveAllBlockAction(m, p));
        addToBot(new MakeScrapAction(magicNumber));
    }
}
