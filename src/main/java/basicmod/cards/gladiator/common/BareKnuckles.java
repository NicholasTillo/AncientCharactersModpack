package basicmod.cards.gladiator.common;

import basicmod.cards.BaseCard;
import basicmod.cards.gladiator.Weapon;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class BareKnuckles extends BaseCard {
    public static final String ID = makeID(BareKnuckles.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            1
    );
    private static final int DAMAGE = 6;
    private static final int UPG_DAMAGE = 3;
    private static final int BONUS = 4;

    public BareKnuckles() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setMagic(BONUS);
    }

    private static boolean unarmed() {
        return Weapon.current(AbstractDungeon.player) == Weapon.NONE;
    }

    //The shown damage includes the bonus while unarmed (same trick as Perfected Strike).
    private void refreshBaseDamage() {
        baseDamage = (upgraded ? DAMAGE + UPG_DAMAGE : DAMAGE) + (unarmed() ? magicNumber : 0);
    }

    @Override
    public void applyPowers() {
        refreshBaseDamage();
        super.applyPowers();
    }

    @Override
    public void calculateCardDamage(AbstractMonster m) {
        refreshBaseDamage();
        super.calculateCardDamage(m);
    }

    @Override
    public void triggerOnGlowCheck() {
        glowColor = unarmed() ? GOLD_BORDER_GLOW_COLOR.cpy() : BLUE_BORDER_GLOW_COLOR.cpy();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean wasUnarmed = unarmed();
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        if (wasUnarmed) addToBot(new DrawCardAction(p, 1));
    }
}
