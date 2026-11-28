package basicmod.cards.hoarder.common;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.ArtifactPower;
import com.megacrit.cardcrawl.powers.GainStrengthPower;
import com.megacrit.cardcrawl.powers.StrengthPower;

public class ShrinkRay extends BaseCard {
    public static final String ID = makeID(ShrinkRay.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            2
    );
    private static final int BLOCK = 15;
    private static final int UPG_BLOCK = 5;
    private static final int STRENGTH_LOSS = 8;
    private static final int UPG_STRENGTH_LOSS = 2;

    public ShrinkRay() {
        super(ID, info);
        setBlock(BLOCK, UPG_BLOCK);
        setMagic(STRENGTH_LOSS, UPG_STRENGTH_LOSS);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, block));
        //Same as Dark Shackles: lose Strength now, get it back at end of turn. Artifact blocks the loss, so skip the regain.
        addToBot(new ApplyPowerAction(m, p, new StrengthPower(m, -magicNumber), -magicNumber));
        if (!m.hasPower(ArtifactPower.POWER_ID))
            addToBot(new ApplyPowerAction(m, p, new GainStrengthPower(m, magicNumber), magicNumber));
    }
}
