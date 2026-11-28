package basicmod.powers;

import basicmod.actions.Hoarder.MakeScrapAction;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static basicmod.BasicMod.makeID;

public class TrashSpikesPower extends BasePower {
    public static final String POWER_ID = makeID(TrashSpikesPower.class.getSimpleName());

    public TrashSpikesPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    @Override
    public void atEndOfTurn(boolean isPlayer) {
        if (!isPlayer) return;
        //Same intent check as Spot Weakness, for any living enemy.
        for (AbstractMonster m : AbstractDungeon.getMonsters().monsters) {
            if (!m.isDeadOrEscaped() && m.getIntentBaseDmg() >= 0) {
                flash();
                addToBot(new MakeScrapAction(amount, CardGroup.CardGroupType.DISCARD_PILE));
                return;
            }
        }
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
