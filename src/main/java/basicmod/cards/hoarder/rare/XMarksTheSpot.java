package basicmod.cards.hoarder.rare;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInDiscardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.util.ArrayList;
import java.util.Comparator;

public class XMarksTheSpot extends BaseCard {
    public static final String ID = makeID(XMarksTheSpot.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.NONE,
            1
    );
    private static final int CARDS = 3;

    public XMarksTheSpot() {
        super(ID, info);
        setMagic(CARDS);
        setExhaust(true);
        setCostUpgrade(0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        ArrayList<AbstractCard> pool = new ArrayList<>();
        for (AbstractCard c : CardLibrary.getAllCards())
            if (c.color == CardColor.COLORLESS && c.rarity == CardRarity.RARE && !c.hasTag(CardTags.HEALING))
                pool.add(c);
        if (pool.isEmpty()) return;
        pool.sort(Comparator.comparing(c -> c.cardID)); //same seed, same result
        for (int i = 0; i < magicNumber; i++) {
            AbstractCard c = pool.get(AbstractDungeon.cardRandomRng.random(pool.size() - 1)).makeCopy();
            c.upgrade();
            if (c.cost > 0) c.updateCost(-c.cost); //0 for the rest of combat; X and unplayable costs are left alone
            addToBot(new MakeTempCardInDiscardAction(c, 1));
        }
    }
}
