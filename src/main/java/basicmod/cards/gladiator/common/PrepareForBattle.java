package basicmod.cards.gladiator.common;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.NextTurnBlockPower;
import com.megacrit.cardcrawl.powers.WeakPower;

public class PrepareForBattle extends BaseCard {
    public static final String ID = makeID(PrepareForBattle.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            1
    );
    private static final int WEAK = 1;
    private static final int UPG_WEAK = 1;
    private static final int BLOCK = 8;
    private static final int UPG_BLOCK = 3;

    public PrepareForBattle() {
        super(ID, info);
        setMagic(WEAK, UPG_WEAK);
        setBlock(BLOCK, UPG_BLOCK);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(m, p, new WeakPower(m, magicNumber, false), magicNumber));
        addToBot(new ApplyPowerAction(p, p, new NextTurnBlockPower(p, block), block));
    }
}
