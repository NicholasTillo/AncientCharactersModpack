package basicmod.cards.gladiator.common;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class DrawAttacks extends BaseCard {
    public static final String ID = makeID(DrawAttacks.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            0
    );
    private static final int UPG_EXTRA = 1;

    public DrawAttacks() {
        super(ID, info);
        setMagic(0, UPG_EXTRA); //extra cards drawn
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int attacks = (int) AbstractDungeon.actionManager.cardsPlayedThisTurn.stream().filter(c -> c.type == CardType.ATTACK).count();
        int draw = attacks + magicNumber;
        if (draw > 0) addToBot(new DrawCardAction(p, draw));
    }
}
