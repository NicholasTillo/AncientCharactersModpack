package basicmod.powers;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static basicmod.BasicMod.makeID;

//The next time this enemy attacks you, even if fully blocked, it takes this much damage. Then it's gone.
public class TrapPower extends BasePower {
    public static final String POWER_ID = makeID(TrapPower.class.getSimpleName());

    private boolean sprung;

    public TrapPower(AbstractCreature owner, AbstractCreature source, int amount) {
        super(POWER_ID, PowerType.DEBUFF, false, owner, source, amount);
    }

    //onAttack runs on the attacker's powers for every hit, blocked or not. Multi-hit attacks spring it once.
    @Override
    public void onAttack(DamageInfo info, int damageAmount, AbstractCreature target) {
        if (sprung || info.type != DamageInfo.DamageType.NORMAL || target != AbstractDungeon.player) return;
        sprung = true;
        flash();
        addToTop(new RemoveSpecificPowerAction(owner, owner, this));
        addToTop(new DamageAction(owner, new DamageInfo(AbstractDungeon.player, amount, DamageInfo.DamageType.THORNS), AbstractGameAction.AttackEffect.SLASH_HEAVY));
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
