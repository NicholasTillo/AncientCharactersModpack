package basicmod.powers;

import basicmod.actions.Gladiator.WeaponSwing;
import basicmod.cards.gladiator.Weapon;
import basicmod.cards.gladiator.WeaponStrikeCard;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static basicmod.BasicMod.makeID;

//Every hit of attack damage you deal also Weapon Strikes that enemy (once per stack), right after the hit.
//Weapon Strike hits themselves don't count. If the hit came from an upgraded card, the strike uses upgraded weapon values.
public class WeaponVersatilityPower extends BasePower {
    public static final String POWER_ID = makeID(WeaponVersatilityPower.class.getSimpleName());

    //Copies of the Weapon Versatility card, only used to work out Weapon Strike damage.
    private final WeaponStrikeCard normal, upgraded;

    public WeaponVersatilityPower(AbstractCreature owner, int amount, WeaponStrikeCard normal, WeaponStrikeCard upgraded) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
        this.normal = normal;
        this.upgraded = upgraded;
    }

    //onAttack runs on the attacker's powers for every hit, blocked or not (same hook as Envenom).
    @Override
    public void onAttack(DamageInfo info, int damageAmount, AbstractCreature target) {
        if (info.type != DamageInfo.DamageType.NORMAL || info instanceof Weapon.WeaponHit) return;
        if (!(target instanceof AbstractMonster) || target == owner) return;
        //The card being played stays in cardInUse until it finishes, so its hits can tell if it was upgraded.
        AbstractCard from = AbstractDungeon.player.cardInUse;
        WeaponStrikeCard striker = from != null && from.upgraded ? upgraded : normal;
        flash();
        for (int i = 0; i < amount; i++)
            addToTop(new WeaponSwing(striker, (AbstractMonster) target));
    }

    @Override
    public void updateDescription() {
        description = amount == 1 ? DESCRIPTIONS[0] : DESCRIPTIONS[1] + amount + DESCRIPTIONS[2];
    }
}
