package basicmod.powers;

import basicmod.cards.hoarder.common.DropTail;
import basicmod.cards.hoarder.common.LizardFlip;
import basicmod.cards.hoarder.common.LizardKick;
import basicmod.cards.hoarder.rare.LizardBite;
import basicmod.cards.hoarder.uncommon.LizardArmour;
import basicmod.cards.hoarder.uncommon.LizardStomp;
import basicmod.cards.hoarder.uncommon.TailWhip;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardBrieflyEffect;

import static basicmod.BasicMod.makeID;

public class SuperLizardPower extends BasePower {
    public static final String POWER_ID = makeID(SuperLizardPower.class.getSimpleName());
    //Lizard Dab is left out because it's X cost.
    private static final String[] LIZARDS = {
            LizardKick.ID, LizardFlip.ID, DropTail.ID, LizardArmour.ID, LizardStomp.ID, TailWhip.ID, LizardBite.ID
    };

    private boolean upgraded;

    public SuperLizardPower(AbstractCreature owner, int amount, boolean upgraded) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
        this.upgraded = upgraded;
        updateDescription();
    }

    public void setUpgraded() {
        upgraded = true;
        updateDescription();
    }

    @Override
    public void atEndOfTurn(boolean isPlayer) {
        if (!isPlayer) return;
        flash();
        for (int i = 0; i < amount; i++) {
            AbstractCard c = CardLibrary.getCard(LIZARDS[AbstractDungeon.cardRandomRng.random(LIZARDS.length - 1)]).makeCopy();
            if (upgraded) c.upgrade();
            addToBot(new AbstractGameAction() {
                @Override
                public void update() {
                    isDone = true;
                    AbstractMonster m = AbstractDungeon.getMonsters().getRandomMonster(null, true, AbstractDungeon.cardRandomRng);
                    if (m == null) return;
                    AbstractPlayer p = AbstractDungeon.player;
                    //The card's effect is used straight away rather than queued: the end of turn clears the card queue.
                    //ponytail: so "whenever you play a card" effects don't see it; patch the queue clear if that matters.
                    c.calculateCardDamage(m);
                    AbstractDungeon.effectList.add(new ShowCardBrieflyEffect(c.makeStatEquivalentCopy()));
                    c.use(p, m);
                }
            });
        }
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + (upgraded ? DESCRIPTIONS[2] : DESCRIPTIONS[1]);
    }
}
