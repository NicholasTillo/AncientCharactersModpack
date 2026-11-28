package basicmod.cards.gladiator.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class Condemn extends BaseCard {
    public static final String ID = makeID(Condemn.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            2
    );
    private static final int DAMAGE = 16;
    private static final int UPG_DAMAGE = 4;

    public Condemn() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
    }

    //Doubled base damage against a target below half HP, so the card shows the real number while aiming.
    @Override
    public void calculateCardDamage(AbstractMonster m) {
        int base = upgraded ? DAMAGE + UPG_DAMAGE : DAMAGE;
        baseDamage = Mercy.belowHalf(m) ? base * 2 : base;
        super.calculateCardDamage(m);
    }

    @Override
    public void applyPowers() {
        baseDamage = upgraded ? DAMAGE + UPG_DAMAGE : DAMAGE;
        super.applyPowers();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        calculateCardDamage(m);
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_HEAVY));
    }
}
