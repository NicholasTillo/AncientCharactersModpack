package basicmod.cards.hoarder.rare;

import basicmod.cards.BaseCard;
import basicmod.cards.CustomTags;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.evacipated.cardcrawl.mod.stslib.actions.common.SelectCardsInHandAction;
import com.megacrit.cardcrawl.actions.common.ExhaustSpecificCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class SnakeOilBusiness extends BaseCard {
    public static final String ID = makeID(SnakeOilBusiness.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.NONE,
            1
    );
    private static final int GOLD = 15;
    private static final int UPG_GOLD = 5;

    public SnakeOilBusiness() {
        super(ID, info);
        setMagic(GOLD, UPG_GOLD);
        setExhaust(true);
    }

    //At least 1 Scrap must be exhausted, so it can't be played without one.
    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        if (!super.canUse(p, m)) return false;
        if (p.hand.group.stream().noneMatch(c -> c.hasTag(CustomTags.SCRAP))) {
            cantUseMessage = cardStrings.EXTENDED_DESCRIPTION[1];
            return false;
        }
        return true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new SelectCardsInHandAction(99, cardStrings.EXTENDED_DESCRIPTION[0], true, false,
                c -> c.hasTag(CustomTags.SCRAP), cards -> {
            if (cards.isEmpty()) return;
            p.gainGold(magicNumber * cards.size());
            CardCrawlGame.sound.play("GOLD_GAIN");
            //StSLib returns the chosen cards to hand after this callback, so exhaust them via queued actions.
            for (AbstractCard c : cards) addToTop(new ExhaustSpecificCardAction(c, p.hand));
        }));
    }
}
