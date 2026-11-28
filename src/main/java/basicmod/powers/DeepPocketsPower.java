package basicmod.powers;

import basicmod.cards.CustomTags;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;

import static basicmod.BasicMod.makeID;

//Scrap is only ever kept from the hand, so retaining every Scrap in hand covers all of them. Extra stacks do nothing.
public class DeepPocketsPower extends BasePower {
    public static final String POWER_ID = makeID(DeepPocketsPower.class.getSimpleName());

    public DeepPocketsPower(AbstractCreature owner) {
        super(POWER_ID, PowerType.BUFF, false, owner, -1);
    }

    //Same as Equilibrium.
    @Override
    public void atEndOfTurn(boolean isPlayer) {
        if (!isPlayer) return;
        for (AbstractCard c : AbstractDungeon.player.hand.group)
            if (c.hasTag(CustomTags.SCRAP) && !c.isEthereal) c.retain = true;
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0];
    }
}
