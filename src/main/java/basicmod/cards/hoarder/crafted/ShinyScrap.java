package basicmod.cards.hoarder.crafted;

import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//Crafted from Scrap in the Tinkering Tools menu. SPECIAL, so it never shows up as a card reward.
//Upgrading doubles every number; the only way to get it upgraded is Better Merchandise.
public class ShinyScrap extends CraftedCard {
    public static final String ID = makeID(ShinyScrap.class.getSimpleName());
    private static final CardStats info = new CardStats(
            CardColor.COLORLESS,
            CardType.SKILL,
            CardRarity.SPECIAL,
            CardTarget.SELF,
            0
    );

    public ShinyScrap() {
        super(ID, info);
        setMagic(1, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DrawCardAction(p, magicNumber));
    }
}
