package basicmod.cards.gladiator;

import basicmod.actions.Gladiator.EquipWeaponAction;
import basicmod.powers.BleedPower;
import basicmod.powers.DualWieldPower;
import basicmod.powers.WeaponPower;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.AbstractGameAction.AttackEffect;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.ExhaustAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.UIStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.DexterityPower;
import com.megacrit.cardcrawl.powers.FrailPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.powers.WeakPower;

import java.util.ArrayList;
import java.util.List;

import static basicmod.BasicMod.makeID;

//The weapons a Weapon Strike can use. The equipped one is held by WeaponPower; no WeaponPower means unarmed (NONE).
//Each weapon has a strike value and an upgraded strike value (used by upgraded Weapon Strike cards),
//for its damage and for its effect (magic).
//To add a weapon: add an entry here, its name and description in UIStrings.json under "Weapons", and an Equip card.
public enum Weapon {
    SWORD(6, 9, 0, 0) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            hit(source, target, damage, AttackEffect.SLASH_DIAGONAL);
        }
    },
    //magic: Vulnerable applied
    WARPICK(6, 8, 1, 2) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            //addToTop runs last-queued first: damage, then Vulnerable (like Bash)
            AbstractDungeon.actionManager.addToTop(new ApplyPowerAction(target, source, new VulnerablePower(target, magic, false), magic));
            hit(source, target, damage, AttackEffect.SLASH_VERTICAL);
        }
    },
    //magic: Block gained
    CLUB_AND_SHIELD(3, 4, 3, 4) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            //damage, then Block
            AbstractDungeon.actionManager.addToTop(new GainBlockAction(source, source, blockWithPowers(source, magic)));
            hit(source, target, damage, AttackEffect.BLUNT_HEAVY);
        }
    },
    //magic: cards Exhausted from hand
    CLEAVER(8, 11, 1, 1) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            //damage, then you choose a card in hand to Exhaust
            AbstractDungeon.actionManager.addToTop(new ExhaustAction(magic, false));
            hit(source, target, damage, AttackEffect.SLASH_HEAVY);
        }
    },
    BROADSWORD(14, 18, 0, 0) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            hit(source, target, damage, AttackEffect.SLASH_HEAVY);
        }
    },
    SHIV(4, 6, 0, 0) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            hit(source, target, damage, AttackEffect.SLASH_HORIZONTAL);
        }
    },
    //magic: cards drawn
    METEOR_HAMMER(4, 6, 1, 1) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            AbstractDungeon.actionManager.addToTop(new DrawCardAction(magic));
            hit(source, target, damage, AttackEffect.BLUNT_HEAVY);
        }
    },
    //If the hit doesn't kill, the Glass Cannon breaks (just it; a second weapon from Dual Wield Form stays).
    GLASS_CANNON(20, 26, 0, 0) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            AbstractDungeon.actionManager.addToTop(new AbstractGameAction() {
                @Override
                public void update() {
                    isDone = true;
                    if (!killed(target)) addToTop(EquipWeaponAction.breakWeapon(source, GLASS_CANNON));
                }
            });
            hit(source, target, damage, AttackEffect.FIRE);
        }
    },
    //magic: Weak applied
    BOLAS(4, 6, 2, 3) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            AbstractDungeon.actionManager.addToTop(new ApplyPowerAction(target, source, new WeakPower(target, magic, false), magic));
            hit(source, target, damage, AttackEffect.BLUNT_LIGHT);
        }
    },
    //magic: Strength gained, for the rest of combat
    TRAINING_GLOVES(4, 6, 1, 1) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            AbstractDungeon.actionManager.addToTop(new ApplyPowerAction(source, source, new StrengthPower(source, magic), magic));
            hit(source, target, damage, AttackEffect.BLUNT_LIGHT);
        }
    },
    //magic: Bleed applied
    HOOK_CLAWS(4, 6, 1, 1) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            AbstractDungeon.actionManager.addToTop(new ApplyPowerAction(target, source, new BleedPower(target, source, magic), magic));
            hit(source, target, damage, AttackEffect.SLASH_DIAGONAL);
        }
    },
    WARHAMMER(12, 16, 0, 0) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            hit(source, target, damage, AttackEffect.BLUNT_HEAVY);
        }
    },
    //magic: hits per strike
    CHAINS(5, 7, 2, 2) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            for (int i = 0; i < magic; i++)
                hit(source, target, damage, AttackEffect.SLASH_HORIZONTAL);
        }
    },
    //Unarmed: a plain punch.
    NONE(2, 3, 0, 0) {
        @Override
        public void use(AbstractCreature source, AbstractCreature target, int damage, int magic) {
            hit(source, target, damage, AttackEffect.BLUNT_LIGHT);
        }
    };

    private final int damage, upgDamage, magic, upgMagic;

    Weapon(int damage, int upgDamage, int magic, int upgMagic) {
        this.damage = damage;
        this.upgDamage = upgDamage;
        this.magic = magic;
        this.upgMagic = upgMagic;
    }

    //Name and tooltip line from UIStrings "Weapons" (e.g. CLUB_AND_SHIELD -> "Club & Shield", "Deal {D} damage. NL Gain {M} Block.").
    //Read when needed: localization loads after this enum may first be touched.
    private static UIStrings weaponStrings() {
        return CardCrawlGame.languagePack.getUIString(makeID("Weapons"));
    }

    public String displayName() {
        return weaponStrings().TEXT_DICT.get(name());
    }

    public String describe(int damage, int magic) {
        return weaponStrings().TEXT_DICT.get(name() + "_DESC")
                .replace("{D}", Integer.toString(damage))
                .replace("{M}", Integer.toString(magic));
    }

    public int damage(boolean upgraded) {
        return upgraded ? upgDamage : damage;
    }

    public int magic(boolean upgraded) {
        return upgraded ? upgMagic : magic;
    }

    //damage is final: the card already added Strength, Vulnerable, Pen Nib etc.
    public abstract void use(AbstractCreature source, AbstractCreature target, int damage, int magic);

    //The newest weapon held, or NONE if unarmed.
    public static Weapon current(AbstractCreature owner) {
        AbstractPower pow = owner.getPower(WeaponPower.POWER_ID);
        return pow instanceof WeaponPower && !((WeaponPower) pow).held.isEmpty() ? ((WeaponPower) pow).newest() : NONE;
    }

    //What one Weapon Strike hits with: every weapon held, oldest first. An empty hand punches (NONE),
    //so unarmed is one punch, or two with Dual Wield Form.
    public static List<Weapon> striking(AbstractCreature owner) {
        AbstractPower pow = owner.getPower(WeaponPower.POWER_ID);
        ArrayList<Weapon> list = pow instanceof WeaponPower ? new ArrayList<>(((WeaponPower) pow).held) : new ArrayList<>();
        int hands = owner.hasPower(DualWieldPower.POWER_ID) ? 2 : 1;
        while (list.size() < hands) list.add(NONE);
        return list;
    }

    //addToTop, not addToBot: use() runs inside WeaponSwing, so the hit happens right away
    //instead of after everything else already queued.
    protected static void hit(AbstractCreature source, AbstractCreature target, int damage, AttackEffect effect) {
        AbstractDungeon.actionManager.addToTop(new DamageAction(target, new WeaponHit(source, damage), effect));
    }

    //Damage from a Weapon Strike. Marked so Weapon Versatility doesn't add strikes to its own strikes forever.
    public static class WeaponHit extends DamageInfo {
        public WeaponHit(AbstractCreature source, int damage) {
            super(source, damage, DamageType.NORMAL);
        }
    }

    //Same kill check as Feed: half-dead enemies (Darklings, Awakened One) don't count.
    public static boolean killed(AbstractCreature target) {
        return (target.isDying || target.currentHealth <= 0) && !target.halfDead;
    }

    //Weapon Block isn't on a card, so add Dexterity and Frail here, the way a card's Block would.
    protected static int blockWithPowers(AbstractCreature source, int block) {
        AbstractPower dex = source.getPower(DexterityPower.POWER_ID);
        if (dex != null) block += dex.amount;
        if (source.hasPower(FrailPower.POWER_ID)) block = (int) Math.floor(block * 0.75f);
        return Math.max(0, block);
    }
}
