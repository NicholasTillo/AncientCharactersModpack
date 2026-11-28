package basicmod.cards.gladiator.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class RoseToTheCrowd extends BaseCard {
    public static final String ID = makeID(RoseToTheCrowd.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );
    private static final int BLOCK = 8;
    private static final int UPG_BLOCK = 3;
    private static final int DRAW = 2;
    private static final int BLOCK_LIMIT = 10;

    public RoseToTheCrowd() {
        super(ID, info);
        setBlock(BLOCK, UPG_BLOCK);
        setMagic(DRAW);
    }

    @Override
    public void triggerOnGlowCheck() {
        glowColor = AbstractDungeon.player.currentBlock < BLOCK_LIMIT ? GOLD_BORDER_GLOW_COLOR.cpy() : BLUE_BORDER_GLOW_COLOR.cpy();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean low = p.currentBlock < BLOCK_LIMIT; //checked before this card's Block
        addToBot(new GainBlockAction(p, p, block));
        if (low) addToBot(new DrawCardAction(p, magicNumber));
    }
}
