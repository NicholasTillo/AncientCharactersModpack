package basicmod.cards.gladiator.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.ArtifactPower;
import com.megacrit.cardcrawl.powers.GainStrengthPower;
import com.megacrit.cardcrawl.powers.StrengthPower;

public class GrappleTheTiger extends BaseCard {
    public static final String ID = makeID(GrappleTheTiger.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            2
    );
    private static final int DAMAGE = 12;
    private static final int UPG_DAMAGE = 4;
    private static final int STRENGTH_DOWN = 5;

    public GrappleTheTiger() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setMagic(STRENGTH_DOWN);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        //Same as Dark Shackles: lose Strength now, get it back at end of turn. Artifact blocks the loss, so skip the regain.
        addToBot(new ApplyPowerAction(m, p, new StrengthPower(m, -magicNumber), -magicNumber));
        if (!m.hasPower(ArtifactPower.POWER_ID))
            addToBot(new ApplyPowerAction(m, p, new GainStrengthPower(m, magicNumber), magicNumber));
    }
}
