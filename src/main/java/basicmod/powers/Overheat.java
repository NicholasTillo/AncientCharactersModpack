package basicmod.powers;

import basemod.BaseMod;
import basicmod.cards.apostle.common.Wisps;
import basicmod.relics.ProjectorWisp;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.evacipated.cardcrawl.mod.stslib.patches.bothInterfaces.OnReceivePowerPatch;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.LoseStrengthPower;
import com.megacrit.cardcrawl.powers.StrengthPower;

import java.util.ArrayList;

import static basicmod.BasicMod.makeID;

public class Overheat extends BasePower{
    public static final String POWER_ID = makeID(Overheat.class.getSimpleName());
    //The combat room of the most recent Overheat. Compare with AbstractDungeon.getCurrRoom() to ask "Overheated this combat?"
    public static AbstractRoom overheatedIn;

    public Overheat(AbstractCreature owner) {
        super(POWER_ID, AbstractPower.PowerType.BUFF, false, owner, 1);
    }
    @Override
    public void onInitialApplication() {
        overheatedIn = AbstractDungeon.getCurrRoom();
        //Draw 3
        // Gain 3 Energy
        // Gain 3 Strength.
        addToBot(new DrawCardAction(3));
        addToBot(new GainEnergyAction(3));
        addToBot(new ApplyPowerAction(owner, owner, new StrengthPower(owner, 3), 3));
        addToBot(new ApplyPowerAction(owner, owner, new LoseStrengthPower(owner, 3), 3));
        AbstractPlayer p = AbstractDungeon.player;
        if (p.hasRelic(ProjectorWisp.ID)) {
            AbstractCard attack = ProjectorWisp.randomWaxyAttack();
            if (attack != null) {
                p.getRelic(ProjectorWisp.ID).flash();
                addToBot(new MakeTempCardInHandAction(attack, 1));
            }
        }
        for (CardGroup pile : new CardGroup[]{p.drawPile, p.discardPile}) {
            for (AbstractCard c : new ArrayList<>(pile.group)) {
                if (c instanceof Wisps && p.hand.size() < BaseMod.MAX_HAND_SIZE) {
                    pile.moveToHand(c, pile);
                }
            }
        }
    }

    @Override
    public void atEndOfRound() {
        addToBot(new RemoveSpecificPowerAction(owner, owner, this));
        if (!owner.hasPower(Timer.POWER_ID) && !owner.hasPower(TheWorldAflamePower.POWER_ID)) //these keep Burnout away
            addToBot(new ApplyPowerAction(owner,owner,new Burnout(owner)));
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0];
    }

}

