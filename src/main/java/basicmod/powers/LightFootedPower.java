package basicmod.powers;

import basicmod.cards.gladiator.Weapon;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.core.AbstractCreature;

import static basicmod.BasicMod.makeID;

//If you swapped weapons last turn, draw cards at the start of this one.
public class LightFootedPower extends BasePower implements OnWeaponSwap {
    public static final String POWER_ID = makeID(LightFootedPower.class.getSimpleName());

    private boolean swapped;

    public LightFootedPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public void onWeaponSwap(Weapon from, Weapon to) {
        swapped = true;
    }

    //Runs before start-of-turn swaps (Weapon Loading) resolve, so those count toward next turn.
    @Override
    public void atStartOfTurnPostDraw() {
        if (swapped) {
            flash();
            addToBot(new DrawCardAction(owner, amount));
        }
        swapped = false;
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
