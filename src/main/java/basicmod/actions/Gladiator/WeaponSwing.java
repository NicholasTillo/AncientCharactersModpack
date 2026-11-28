package basicmod.actions.Gladiator;

import basicmod.cards.gladiator.Weapon;
import basicmod.cards.gladiator.WeaponStrikeCard;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.util.List;

//One Weapon Strike. The weapons and damage are worked out when it lands, so a weapon equipped
//earlier in the same play is the one used. With Dual Wield Form it hits once per hand.
//An upgraded card uses the weapons' upgraded values.
public class WeaponSwing extends AbstractGameAction {
    private final WeaponStrikeCard card;

    //Pass a null target to hit a random enemy, picked when the swing happens.
    public WeaponSwing(WeaponStrikeCard card, AbstractMonster target) {
        this.card = card;
        this.target = target;
        this.source = AbstractDungeon.player;
    }

    @Override
    public void update() {
        isDone = true;
        if (target == null)
            target = AbstractDungeon.getMonsters().getRandomMonster(null, true, AbstractDungeon.cardRandomRng);
        if (target == null || target.isDeadOrEscaped()) return;
        AbstractMonster m = (AbstractMonster) target;
        List<Weapon> weapons = Weapon.striking(source);
        //Each use() queues with addToTop, so go backwards to make the first weapon hit first.
        for (int i = weapons.size() - 1; i >= 0; i--) {
            Weapon w = weapons.get(i);
            int dmg = card.damageWith(w, m); //weapon damage plus Strength, Vulnerable, Pen Nib etc.
            w.use(source, m, dmg, w.magic(card.upgraded));
        }
    }
}
