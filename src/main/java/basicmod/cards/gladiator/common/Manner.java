package basicmod.cards.gladiator.common;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.util.ArrayList;

public class Manner extends BaseCard {
    public static final String ID = makeID(Manner.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            1
    );
    private static final int BLOCK = 7;
    private static final int UPG_BLOCK = 3;

    public Manner() {
        super(ID, info);
        setBlock(BLOCK, UPG_BLOCK);
    }

    //Same check as Follow-Up. back = 1 asks about the last card played; once a card is being played
    //it is already last in the list, so it uses back = 2 to look at the one before it.
    static boolean lastPlayedWasAttack(int back) {
        ArrayList<AbstractCard> played = AbstractDungeon.actionManager.cardsPlayedThisCombat;
        return played.size() >= back && played.get(played.size() - back).type == CardType.ATTACK;
    }

    @Override
    public void triggerOnGlowCheck() {
        glowColor = lastPlayedWasAttack(1) ? GOLD_BORDER_GLOW_COLOR.cpy() : BLUE_BORDER_GLOW_COLOR.cpy();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, block));
        if (lastPlayedWasAttack(2)) addToBot(new DrawCardAction(p, 1));
    }
}
