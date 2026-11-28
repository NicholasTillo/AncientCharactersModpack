package basicmod.cards.hoarder.uncommon;

import basicmod.actions.Hoarder.MillAction;
import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class Mindsculpt extends BaseCard {
    public static final String ID = makeID(Mindsculpt.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public Mindsculpt() {
        super(ID, info);
        setCostUpgrade(0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        //Wrapped in an action so the draw pile is counted when this resolves. Half is rounded down.
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                addToTop(new MillAction(p.drawPile.size() / 2));
            }
        });
    }
}
