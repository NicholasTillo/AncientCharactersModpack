package basicmod.cards.hoarder.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class GenericBlast extends BaseCard {
    public static final String ID = makeID(GenericBlast.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1
    );
    private static final int DAMAGE = 5;
    private static final int UPG_DAMAGE = 3;
    private static final int PER_COLORLESS = 1;
    private static final int UPG_PER_COLORLESS = 1;

    public GenericBlast() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setMagic(PER_COLORLESS, UPG_PER_COLORLESS);
    }

    private static int colorlessPlayedThisCombat() {
        return (int) AbstractDungeon.actionManager.cardsPlayedThisCombat.stream()
                .filter(c -> c.color == CardColor.COLORLESS).count();
    }

    //Same as Perfected Strike: the bonus is added to base damage only while damage is calculated.
    @Override
    public void applyPowers() {
        int realBase = baseDamage;
        baseDamage += magicNumber * colorlessPlayedThisCombat();
        super.applyPowers();
        baseDamage = realBase;
        isDamageModified = damage != baseDamage;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int realBase = baseDamage;
        baseDamage += magicNumber * colorlessPlayedThisCombat();
        super.calculateCardDamage(mo);
        baseDamage = realBase;
        isDamageModified = damage != baseDamage;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
    }
}
