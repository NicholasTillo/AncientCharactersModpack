package basicmod.cards.hoarder.crafted;

import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//Crafted from Scrap in the Tinkering Tools menu. SPECIAL, so it never shows up as a card reward.
//Upgrading doubles every number; the only way to get it upgraded is Better Merchandise.
public class ScrapBuckler extends CraftedCard {
    public static final String ID = makeID(ScrapBuckler.class.getSimpleName());
    private static final CardStats info = new CardStats(
            CardColor.COLORLESS,
            CardType.SKILL,
            CardRarity.SPECIAL,
            CardTarget.SELF,
            0
    );

    public ScrapBuckler() {
        super(ID, info);
        setBlock(4, 4);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, block));
    }
}
