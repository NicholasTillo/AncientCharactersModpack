package basicmod.cards.gladiator.common;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.utility.NewQueueCardAction;
import com.megacrit.cardcrawl.actions.utility.UnlimboAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.util.ArrayList;

public class Plem extends BaseCard {
    public static final String ID = makeID(Plem.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            2
    );
    private static final int BLOCK = 8;
    private static final int UPG_BLOCK = 3;

    public Plem() {
        super(ID, info);
        setBlock(BLOCK, UPG_BLOCK);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, block));
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                ArrayList<AbstractCard> attacks = new ArrayList<>();
                for (AbstractCard c : p.hand.group)
                    if (c.type == CardType.ATTACK) attacks.add(c);
                if (attacks.isEmpty()) return;
                AbstractCard c = attacks.get(AbstractDungeon.cardRandomRng.random(attacks.size() - 1));
                //Same steps as the base game PlayTopCardAction, but taken from the hand: free, random target.
                p.hand.group.remove(c);
                AbstractDungeon.getCurrRoom().souls.remove(c);
                p.limbo.group.add(c);
                c.target_x = Settings.WIDTH / 2f + 200f * Settings.scale;
                c.target_y = Settings.HEIGHT / 2f;
                c.targetAngle = 0f;
                c.targetDrawScale = 0.75f;
                c.freeToPlayOnce = true;
                c.applyPowers();
                p.hand.refreshHandLayout();
                addToTop(new NewQueueCardAction(c, true, false, true));
                addToTop(new UnlimboAction(c));
            }
        });
    }
}
