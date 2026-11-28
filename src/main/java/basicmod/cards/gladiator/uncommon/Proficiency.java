package basicmod.cards.gladiator.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//Upgrade every starting Strike in your hand, draw pile and discard pile, for this combat.
public class Proficiency extends BaseCard {
    public static final String ID = makeID(Proficiency.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public Proficiency() {
        super(ID, info);
        setCostUpgrade(0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                for (CardGroup g : new CardGroup[]{p.hand, p.drawPile, p.discardPile})
                    for (AbstractCard c : g.group)
                        if (c.hasTag(CardTags.STARTER_STRIKE) && c.canUpgrade()) {
                            c.upgrade();
                            if (g == p.hand) c.superFlash();
                        }
                p.hand.applyPowers();
            }
        });
    }
}
