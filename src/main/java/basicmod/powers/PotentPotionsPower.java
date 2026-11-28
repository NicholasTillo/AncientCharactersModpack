package basicmod.powers;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.potions.AbstractPotion;

import static basicmod.BasicMod.makeID;

//Doubles potion potency, the same way Sacred Bark does, until a potion is used. Each stack covers one potion.
public class PotentPotionsPower extends BasePower {
    public static final String POWER_ID = makeID(PotentPotionsPower.class.getSimpleName());

    public PotentPotionsPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public void onInitialApplication() {
        //Queued so the power is on the player before the potions recalculate.
        addToTop(refreshPotions());
    }

    //Called from BasicMod.receivePostPotionUse.
    public void onPotionUsed() {
        flash();
        addToBot(new ReducePowerAction(owner, owner, this, 1));
        addToBot(refreshPotions());
    }

    //Potions store their potency when created, so they have to recalculate (Sacred Bark does the same).
    private static AbstractGameAction refreshPotions() {
        return new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                for (AbstractPotion potion : AbstractDungeon.player.potions)
                    potion.initializeData();
            }
        };
    }

    @Override
    public void updateDescription() {
        description = amount == 1 ? DESCRIPTIONS[0] : DESCRIPTIONS[1] + amount + DESCRIPTIONS[2];
    }

    @SpirePatch(clz = AbstractPotion.class, method = "getPotency", paramtypez = {})
    public static class DoublePotency {
        @SpirePostfixPatch
        public static int Postfix(int potency, AbstractPotion potion) {
            if (AbstractDungeon.player != null && AbstractDungeon.player.hasPower(POWER_ID))
                return potency * 2;
            return potency;
        }
    }
}
