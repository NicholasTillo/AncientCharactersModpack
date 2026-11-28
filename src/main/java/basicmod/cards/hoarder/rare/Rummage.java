package basicmod.cards.hoarder.rare;

import basemod.BaseMod;
import basicmod.actions.Hoarder.ReturnToHandAction;
import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class Rummage extends BaseCard {
    public static final String ID = makeID(Rummage.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.NONE,
            1
    );

    public Rummage() {
        super(ID, info);
        setExhaust(true);
        setCostUpgrade(0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                //returnCard triggers return-to-hand effects.
                while (p.hand.size() < BaseMod.MAX_HAND_SIZE && !p.discardPile.isEmpty())
                    ReturnToHandAction.returnCard(p.discardPile.group.get(AbstractDungeon.cardRandomRng.random(p.discardPile.size() - 1)));
                p.hand.refreshHandLayout();
            }
        });
    }
}
