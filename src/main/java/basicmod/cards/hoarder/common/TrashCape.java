package basicmod.cards.hoarder.common;

import basicmod.actions.Hoarder.MillAction;
import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class TrashCape extends BaseCard {
    public static final String ID = makeID(TrashCape.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            1
    );
    private static final int MILL = 3;

    public TrashCape() {
        super(ID, info);
        setMagic(MILL);
        setCostUpgrade(0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new MillAction(magicNumber));
        //Wrapped in an action so the discard pile is counted after the mill.
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                if (!p.discardPile.isEmpty())
                    addToTop(new GainBlockAction(p, p, p.discardPile.size()));
            }
        });
    }
}
