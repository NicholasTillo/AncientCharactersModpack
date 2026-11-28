package basicmod.powers;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static basicmod.BasicMod.makeID;

//Debuff on an enemy. amount is the damage taken whenever the player draws a Scrap (triggered from Scrap.triggerWhenDrawn).
public class ScrapweakPower extends BasePower {
    public static final String POWER_ID = makeID(ScrapweakPower.class.getSimpleName());

    public ScrapweakPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.DEBUFF, false, owner, amount);
    }

    public void onScrapDrawn() {
        flash();
        //THORNS damage: not an attack, so Strength and Weak do not change it.
        addToBot(new DamageAction(owner, new DamageInfo(AbstractDungeon.player, amount, DamageInfo.DamageType.THORNS), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
