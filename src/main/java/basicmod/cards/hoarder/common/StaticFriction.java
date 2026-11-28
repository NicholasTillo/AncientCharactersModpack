package basicmod.cards.hoarder.common;

import basicmod.actions.Hoarder.ReturnToHandAction;
import basicmod.cards.BaseCard;
import basicmod.cards.CustomTags;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.AttackDamageRandomEnemyAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class StaticFriction extends BaseCard {
    public static final String ID = makeID(StaticFriction.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ALL_ENEMY,
            1
    );
    private static final int DAMAGE = 8;
    private static final int UPG_DAMAGE = 3;

    public StaticFriction() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new AttackDamageRandomEnemyAction(this, AbstractGameAction.AttackEffect.LIGHTNING));
        //Wrapped in an action so the random card is picked when this resolves, not when the card is played.
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                if (p.discardPile.isEmpty()) return;
                AbstractCard c = p.discardPile.getRandomCard(AbstractDungeon.cardRandomRng);
                if (ReturnToHandAction.returnCard(c) && c.hasTag(CustomTags.SCRAP))
                    addToTop(new AttackDamageRandomEnemyAction(StaticFriction.this, AttackEffect.LIGHTNING));
            }
        });
    }
}
