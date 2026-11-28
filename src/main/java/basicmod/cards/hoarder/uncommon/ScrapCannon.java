package basicmod.cards.hoarder.uncommon;

import basicmod.cards.BaseCard;
import basicmod.cards.hoarder.special.Scrap;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class ScrapCannon extends BaseCard {
    public static final String ID = makeID(ScrapCannon.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1
    );
    private static final int DAMAGE = 8;
    private static final int UPG_DAMAGE = 3;
    private static final int PER_SCRAP = 3;
    private static final int UPG_PER_SCRAP = 1;

    public ScrapCannon() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setMagic(PER_SCRAP, UPG_PER_SCRAP);
    }

    //Same as Perfected Strike: the bonus is added to base damage only while damage is calculated.
    @Override
    public void applyPowers() {
        int realBase = baseDamage;
        baseDamage += magicNumber * Scrap.madeThisCombat;
        super.applyPowers();
        baseDamage = realBase;
        isDamageModified = damage != baseDamage;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int realBase = baseDamage;
        baseDamage += magicNumber * Scrap.madeThisCombat;
        super.calculateCardDamage(mo);
        baseDamage = realBase;
        isDamageModified = damage != baseDamage;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
    }
}
