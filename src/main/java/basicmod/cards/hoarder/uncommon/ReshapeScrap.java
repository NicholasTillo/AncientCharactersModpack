package basicmod.cards.hoarder.uncommon;

import basicmod.cards.BaseCard;
import basicmod.cards.CustomTags;
import basicmod.cards.hoarder.special.ScrapShield;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.util.ArrayList;

public class ReshapeScrap extends BaseCard {
    public static final String ID = makeID(ReshapeScrap.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1
    );
    private static final int DAMAGE = 8;
    private static final int UPG_DAMAGE = 3;

    public ReshapeScrap() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        cardsToPreview = new ScrapShield();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
        //Wrapped in an action so the Scrap is picked when this resolves, not when the card is played.
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                ArrayList<AbstractCard> scraps = new ArrayList<>();
                for (AbstractCard c : p.hand.group)
                    if (c.hasTag(CustomTags.SCRAP)) scraps.add(c);
                if (scraps.isEmpty()) return;
                p.hand.removeCard(scraps.get(AbstractDungeon.cardRandomRng.random(scraps.size() - 1)));
                addToTop(new MakeTempCardInHandAction(new ScrapShield()));
            }
        });
    }
}
