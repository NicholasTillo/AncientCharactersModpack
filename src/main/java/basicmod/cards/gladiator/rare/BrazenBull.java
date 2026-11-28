package basicmod.cards.gladiator.rare;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.evacipated.cardcrawl.mod.stslib.actions.common.StunMonsterAction;
import com.megacrit.cardcrawl.cards.status.Burn;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class BrazenBull extends BaseCard {
    public static final String ID = makeID(BrazenBull.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.ENEMY,
            3
    );
    private static final int BURNS = 2;

    public BrazenBull() {
        super(ID, info);
        setMagic(BURNS);
        setExhaust(true);
        setCostUpgrade(2);
        cardsToPreview = new Burn();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new StunMonsterAction(m, p)); //skips its next turn
        addToBot(new MakeTempCardInHandAction(new Burn(), magicNumber));
    }
}
