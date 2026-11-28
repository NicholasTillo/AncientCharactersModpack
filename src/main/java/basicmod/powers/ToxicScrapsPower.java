package basicmod.powers;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.ArtifactPower;
import com.megacrit.cardcrawl.powers.GainStrengthPower;
import com.megacrit.cardcrawl.powers.PoisonPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.powers.WeakPower;

import static basicmod.BasicMod.makeID;

//Each stack applies 1 of the random debuff.
public class ToxicScrapsPower extends BasePower {
    public static final String POWER_ID = makeID(ToxicScrapsPower.class.getSimpleName());

    public ToxicScrapsPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
    }

    //Called by MillAction for every card milled.
    public void onCardMilled() {
        AbstractMonster m = AbstractDungeon.getMonsters().getRandomMonster(null, true, AbstractDungeon.cardRandomRng);
        if (m == null) return;
        flash();
        switch (AbstractDungeon.cardRandomRng.random(3)) {
            case 0:
                addToBot(new ApplyPowerAction(m, owner, new PoisonPower(m, owner, amount), amount));
                break;
            case 1:
                addToBot(new ApplyPowerAction(m, owner, new WeakPower(m, amount, false), amount));
                break;
            case 2:
                addToBot(new ApplyPowerAction(m, owner, new VulnerablePower(m, amount, false), amount));
                break;
            default:
                //Same as Dark Shackles: lose Strength now, get it back at end of turn. Artifact blocks the loss, so skip the regain.
                addToBot(new ApplyPowerAction(m, owner, new StrengthPower(m, -amount), -amount));
                if (!m.hasPower(ArtifactPower.POWER_ID))
                    addToBot(new ApplyPowerAction(m, owner, new GainStrengthPower(m, amount), amount));
                break;
        }
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + DESCRIPTIONS[1];
    }
}
