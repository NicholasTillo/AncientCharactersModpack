package basicmod.cards.hoarder.rare;

import basicmod.cards.BaseCard;
import basicmod.cards.CustomTags;
import basicmod.cards.hoarder.special.Golem;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class AnimateBody extends BaseCard {
    public static final String ID = makeID(AnimateBody.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.RARE,
            CardTarget.NONE,
            1
    );

    public AnimateBody() {
        super(ID, info);
        setCostUpgrade(0);
        cardsToPreview = new Golem();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                for (CardGroup g : new CardGroup[]{p.hand, p.drawPile, p.discardPile}) {
                    for (int i = 0; i < g.group.size(); i++) {
                        AbstractCard old = g.group.get(i);
                        if (!old.hasTag(CustomTags.SCRAP)) continue;
                        AbstractCard golem = new Golem();
                        golem.current_x = old.current_x;
                        golem.current_y = old.current_y;
                        g.group.set(i, golem);
                    }
                }
                p.hand.refreshHandLayout();
                p.hand.applyPowers();
            }
        });
    }
}
