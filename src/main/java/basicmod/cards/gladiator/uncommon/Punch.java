package basicmod.cards.gladiator.uncommon;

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

public class Punch extends BaseCard {
    public static final String ID = makeID(Punch.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            0
    );
    private static final int DAMAGE = 4;
    private static final int UPG_DAMAGE = 2;

    public Punch() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
    }

    private static boolean unarmed() {
        return Weapon.current(AbstractDungeon.player) == Weapon.NONE;
    }

    @Override
    public void triggerOnGlowCheck() {
        glowColor = unarmed() ? GOLD_BORDER_GLOW_COLOR.cpy() : BLUE_BORDER_GLOW_COLOR.cpy();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int times = unarmed() ? 2 : 1;
        for (int i = 0; i < times; i++) {
            addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
            addToBot(new DrawCardAction(p, 1));
        }
    }
}
