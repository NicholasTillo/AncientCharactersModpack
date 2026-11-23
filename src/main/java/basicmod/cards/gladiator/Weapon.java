package basicmod.cards.gladiator;

import basicmod.character.TheGladiator;
import com.megacrit.cardcrawl.actions.AbstractGameAction.AttackEffect;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.VulnerablePower;

public enum Weapon {
    SWORD(6) {
        @Override
        protected void use(AbstractCreature source, AbstractCreature target, int damage) {
            hit(source, target, damage, AttackEffect.SLASH_DIAGONAL);
        }
    },
    WARPICK(6) {
        @Override
        protected void use(AbstractCreature source, AbstractCreature target, int damage) {
            // addToTop runs last-queued first: damage, then Vulnerable (like Bash)
            AbstractDungeon.actionManager.addToTop(new ApplyPowerAction(target, source, new VulnerablePower(target, 1, false), 1));
            hit(source, target, damage, AttackEffect.SLASH_VERTICAL);
        }
    },
    SHIELD_AND_MACE(4) {
        @Override
        protected void use(AbstractCreature source, AbstractCreature target, int damage) {
            // Block, then damage (like Iron Wave)
            hit(source, target, damage, AttackEffect.BLUNT_HEAVY);
            AbstractDungeon.actionManager.addToTop(new GainBlockAction(source, source, 4));
        }
    },
    NONE(0) {
        @Override
        protected void use(AbstractCreature source, AbstractCreature target, int damage) {
            // ponytail: swinging with no weapon does nothing until unarmed behaviour is decided
        }
    };

    /** Same as upgrading a Strike. */
    public static final int UPGRADE_DAMAGE = 3;

    public final int baseDamage;

    Weapon(int baseDamage) {
        this.baseDamage = baseDamage;
    }

    public int damage(boolean upgraded) {
        return baseDamage + (upgraded ? UPGRADE_DAMAGE : 0);
    }

    public void swing(AbstractCreature source, AbstractCreature target, boolean upgraded, boolean halfDamage) {
        int dmg = damage(upgraded);
        use(source, target, halfDamage ? dmg / 2 : dmg);
    }

    public static Weapon current(AbstractCreature p) {
        return p instanceof TheGladiator ? ((TheGladiator) p).cur_weapon : NONE;
    }

    public static void equip(AbstractCreature p, Weapon weapon) {
        if (p instanceof TheGladiator) ((TheGladiator) p).cur_weapon = weapon;
    }

    public static void drop(AbstractCreature p) {
        equip(p, NONE);
    }

    protected abstract void use(AbstractCreature source, AbstractCreature target, int damage);

    // addToTop, not addToBot: use() runs inside WeaponSwing, so the hit happens right away
    // instead of after everything else already queued.
    protected static void hit(AbstractCreature source, AbstractCreature target, int damage, AttackEffect effect) {
        DamageInfo info = new DamageInfo(source, damage, DamageInfo.DamageType.NORMAL);
        info.applyPowers(source, target); // Strength, Weak, Vulnerable, stances
        AbstractDungeon.actionManager.addToTop(new DamageAction(target, info, effect));
    }
}
