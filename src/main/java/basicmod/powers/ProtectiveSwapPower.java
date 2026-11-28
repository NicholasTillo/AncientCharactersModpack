package basicmod.powers;

import basicmod.cards.gladiator.Weapon;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.core.AbstractCreature;

import static basicmod.BasicMod.makeID;

public class ProtectiveSwapPower extends BasePower implements OnWeaponSwap {
    public static final String POWER_ID = makeID(ProtectiveSwapPower.class.getSimpleName());

    public ProtectiveSwapPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public void onWeaponSwap(Weapon from, Weapon to) {
        flash();
        addToTop(new GainBlockAction(owner, owner, amount));
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
