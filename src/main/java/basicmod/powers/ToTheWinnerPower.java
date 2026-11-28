package basicmod.powers;

import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static basicmod.BasicMod.makeID;

//At the end of combat, gain Gold.
public class ToTheWinnerPower extends BasePower {
    public static final String POWER_ID = makeID(ToTheWinnerPower.class.getSimpleName());

    public ToTheWinnerPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public void onVictory() {
        AbstractDungeon.player.gainGold(amount);
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
