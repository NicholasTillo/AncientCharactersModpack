package basicmod.powers;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.WeakPower;

import static basicmod.BasicMod.makeID;

//Your attacks deal 50% more damage to Weak enemies, per stack. Works on any attack damage, Weapon Strikes included,
//and shows on the card's number like Vulnerable does.
public class AdvantagePower extends BasePower {
    public static final String POWER_ID = makeID(AdvantagePower.class.getSimpleName());
    private static final int PERCENT_PER_STACK = 50;

    public AdvantagePower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + (amount * PERCENT_PER_STACK) + DESCRIPTIONS[1];
    }

    //Weak has no incoming-damage hook of its own, so it uses AbstractPower's; add the bonus there,
    //the same place Vulnerable adds its 50%.
    @SpirePatch(clz = AbstractPower.class, method = "atDamageReceive", paramtypez = {float.class, DamageInfo.DamageType.class})
    public static class WeakTakesMore {
        @SpirePostfixPatch
        public static float Postfix(float result, AbstractPower power, float damage, DamageInfo.DamageType type) {
            if (!(power instanceof WeakPower) || type != DamageInfo.DamageType.NORMAL || !(power.owner instanceof AbstractMonster)) return result;
            if (AbstractDungeon.player == null) return result;
            AbstractPower adv = AbstractDungeon.player.getPower(POWER_ID);
            if (adv == null) return result;
            return result * (1f + adv.amount * PERCENT_PER_STACK / 100f);
        }
    }
}
