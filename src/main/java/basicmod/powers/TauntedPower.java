package basicmod.powers;

import com.evacipated.cardcrawl.modthespire.lib.SpireInstrumentPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.GameActionManager;
import com.megacrit.cardcrawl.actions.animations.AnimateFastAttackAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.actions.common.RollMoveAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import javassist.CannotCompileException;
import javassist.expr.ExprEditor;
import javassist.expr.MethodCall;

import static basicmod.BasicMod.makeID;

//Taunted: on its turn, this enemy skips its own move and attacks you for this much instead, then picks a new move.
//Taunt also changes its intent to show the attack.
public class TauntedPower extends BasePower {
    public static final String POWER_ID = makeID(TauntedPower.class.getSimpleName());

    public TauntedPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.DEBUFF, false, owner, amount);
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }

    //Called in place of the monster's takeTurn. Returns false if it isn't Taunted, so its normal move runs.
    public static boolean forceAttack(AbstractMonster m) {
        TauntedPower pow = (TauntedPower) m.getPower(POWER_ID);
        if (pow == null) return false;
        DamageInfo info = new DamageInfo(m, pow.amount, DamageInfo.DamageType.NORMAL);
        info.applyPowers(m, AbstractDungeon.player); //Strength, Weak, Vulnerable
        AbstractDungeon.actionManager.addToBottom(new AnimateFastAttackAction(m));
        AbstractDungeon.actionManager.addToBottom(new DamageAction(AbstractDungeon.player, info, AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        AbstractDungeon.actionManager.addToBottom(new RemoveSpecificPowerAction(m, m, pow));
        AbstractDungeon.actionManager.addToBottom(new RollMoveAction(m)); //what takeTurn normally does last
        return true;
    }

    //Monsters' turns all go through this one takeTurn call.
    @SpirePatch(clz = GameActionManager.class, method = "getNextAction")
    public static class ReplaceTurn {
        @SpireInstrumentPatch
        public static ExprEditor Instrument() {
            return new ExprEditor() {
                @Override
                public void edit(MethodCall mc) throws CannotCompileException {
                    if (mc.getClassName().equals(AbstractMonster.class.getName()) && mc.getMethodName().equals("takeTurn"))
                        mc.replace("if (!" + TauntedPower.class.getName() + ".forceAttack($0)) { $proceed($$); }");
                }
            };
        }
    }
}
