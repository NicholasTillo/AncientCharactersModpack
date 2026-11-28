package basicmod.powers;

import com.megacrit.cardcrawl.core.AbstractCreature;

import static basicmod.BasicMod.makeID;

//Cards crafted in the Tinkering Tools menu arrive upgraded (crafted upgrades double every number).
//ScrapShopScreen checks for this. Extra copies do nothing.
public class BetterMerchandisePower extends BasePower {
    public static final String POWER_ID = makeID(BetterMerchandisePower.class.getSimpleName());

    public BetterMerchandisePower(AbstractCreature owner) {
        super(POWER_ID, PowerType.BUFF, false, owner, -1);
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0];
    }
}
