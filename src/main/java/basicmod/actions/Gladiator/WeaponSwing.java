package basicmod.actions.Gladiator;

import basicmod.cards.gladiator.Weapon;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

public class WeaponSwing extends AbstractGameAction {
    private final Weapon weapon;
    private final boolean upgraded;
    private final boolean halfDamage;

    public WeaponSwing(AbstractCreature source, AbstractCreature target, Weapon weapon, boolean upgraded) {
        this(source, target, weapon, upgraded, false);
    }

    /** Pass a null target to hit a random enemy, picked when the swing happens. */
    public WeaponSwing(AbstractCreature source, AbstractCreature target, Weapon weapon, boolean upgraded, boolean halfDamage) {
        this.source = source;
        this.target = target;
        this.weapon = weapon;
        this.upgraded = upgraded;
        this.halfDamage = halfDamage;
    }

    @Override
    public void update() {
        if (target == null)
            target = AbstractDungeon.getMonsters().getRandomMonster(null, true, AbstractDungeon.cardRandomRng);
        if (target != null)
            weapon.swing(source, target, upgraded, halfDamage);
        isDone = true;
    }
}
