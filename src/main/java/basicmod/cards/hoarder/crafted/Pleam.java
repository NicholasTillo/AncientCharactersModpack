package basicmod.cards.hoarder.crafted;

import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.ThornsPower;

//Crafted from Scrap in the Tinkering Tools menu. SPECIAL, so it never shows up as a card reward.
//Upgrading doubles every number; the only way to get it upgraded is Better Merchandise.
public class Pleam extends CraftedCard {
    public static final String ID = makeID(Pleam.class.getSimpleName());
    private static final CardStats info = new CardStats(
            CardColor.COLORLESS,
            CardType.SKILL,
            CardRarity.SPECIAL,
            CardTarget.SELF,
            2
    );

    public Pleam() {
        super(ID, info);
        setBlock(40, 40);
        setMagic(10, 10);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, block));
        addToBot(new ApplyPowerAction(p, p, new ThornsPower(p, magicNumber), magicNumber));
    }
}
