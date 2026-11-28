package basicmod.cards.gladiator.rare;

import basicmod.cards.BaseCard;
import basicmod.cards.gladiator.WeaponStrikeCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import java.util.ArrayList;

//Deal huge damage, then Exhaust every Attack that Weapon Strikes (Strikes, Equip cards, swings...) from your hand,
//draw pile and discard pile, for this combat.
public class FeatOfStrength extends BaseCard {
    public static final String ID = makeID(FeatOfStrength.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.RARE,
            CardTarget.ENEMY,
            3
    );
    private static final int DAMAGE = 60;
    private static final int UPG_DAMAGE = 15;

    public FeatOfStrength() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SMASH));
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                for (CardGroup g : new CardGroup[]{p.hand, p.drawPile, p.discardPile})
                    for (AbstractCard c : new ArrayList<>(g.group))
                        if (c instanceof WeaponStrikeCard && c.type == CardType.ATTACK) g.moveToExhaustPile(c);
                p.hand.refreshHandLayout();
            }
        });
    }
}
