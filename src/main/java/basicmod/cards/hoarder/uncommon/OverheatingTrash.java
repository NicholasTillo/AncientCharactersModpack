package basicmod.cards.hoarder.uncommon;

import basicmod.actions.Hoarder.MakeScrapAction;
import basicmod.cards.BaseCard;
import basicmod.cards.CustomTags;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.evacipated.cardcrawl.mod.stslib.actions.common.SelectCardsAction;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.AttackDamageRandomEnemyAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.util.ArrayList;

public class OverheatingTrash extends BaseCard {
    public static final String ID = makeID(OverheatingTrash.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.NONE,
            1
    );
    private static final int DAMAGE = 12;
    private static final int UPG_DAMAGE = 4;

    public OverheatingTrash() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        //Wrapped in an action so the hand is read when this resolves, not when the card is played.
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                if (p.hand.isEmpty()) return;
                addToTop(new SelectCardsAction(new ArrayList<>(p.hand.group), p.hand.size(), cardStrings.EXTENDED_DESCRIPTION[0], true, c -> true, cards -> {
                    int scrapsExhausted = 0;
                    for (AbstractCard c : cards) {
                        if (c.hasTag(CustomTags.SCRAP)) scrapsExhausted++;
                        p.hand.moveToExhaustPile(c);
                    }
                    //addToTop runs last-queued first: new Scrap, then the hits.
                    for (int i = 0; i < scrapsExhausted; i++)
                        addToTop(new AttackDamageRandomEnemyAction(OverheatingTrash.this, AttackEffect.FIRE));
                    addToTop(new MakeScrapAction(cards.size()));
                }));
            }
        });
    }
}
