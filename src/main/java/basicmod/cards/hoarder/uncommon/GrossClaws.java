package basicmod.cards.hoarder.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.powers.WeakPower;

public class GrossClaws extends BaseCard {
    public static final String ID = makeID(GrossClaws.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1
    );
    private static final int DAMAGE = 1;
    private static final int UPG_DAMAGE = 3;
    private static final int DEBUFF = 2;
    private static final int UPG_DEBUFF = 1;

    //Starts on Vulnerable and swaps between Vulnerable and Weak at the start of every turn.
    private boolean appliesVuln = true;

    public GrossClaws() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setMagic(DEBUFF, UPG_DEBUFF);
        setSelfRetain(true);
    }

    private void setMode(boolean vuln) {
        appliesVuln = vuln;
        rawDescription = vuln ? cardStrings.DESCRIPTION : cardStrings.EXTENDED_DESCRIPTION[0];
        initializeDescription();
    }

    @Override
    public void atTurnStart() {
        setMode(!appliesVuln);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
        AbstractPower debuff = appliesVuln ? new VulnerablePower(m, magicNumber, false) : new WeakPower(m, magicNumber, false);
        addToBot(new ApplyPowerAction(m, p, debuff, magicNumber));
    }

    //Copies keep the current mode.
    @Override
    public AbstractCard makeStatEquivalentCopy() {
        GrossClaws copy = (GrossClaws) super.makeStatEquivalentCopy();
        copy.setMode(appliesVuln);
        return copy;
    }
}
