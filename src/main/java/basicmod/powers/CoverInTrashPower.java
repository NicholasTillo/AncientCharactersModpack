package basicmod.powers;

import basicmod.cards.CustomTags;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.PlatedArmorPower;

import static basicmod.BasicMod.makeID;

public class CoverInTrashPower extends BasePower {
    public static final String POWER_ID = makeID(CoverInTrashPower.class.getSimpleName());

    public CoverInTrashPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public void atEndOfTurn(boolean isPlayer) {
        if (!isPlayer) return;
        if (AbstractDungeon.player.hand.group.stream().anyMatch(c -> c.hasTag(CustomTags.SCRAP))) {
            flash();
            addToBot(new ApplyPowerAction(owner, owner, new PlatedArmorPower(owner, amount), amount));
        }
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
