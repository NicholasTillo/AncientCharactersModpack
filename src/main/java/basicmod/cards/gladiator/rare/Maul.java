package basicmod.cards.gladiator.rare;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//Like Claw: deal damage twice, then every Maul gets +1 damage for the rest of combat.
public class Maul extends BaseCard {
    public static final String ID = makeID(Maul.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.RARE,
            CardTarget.ENEMY,
            1
    );
    private static final int DAMAGE = 4;
    private static final int UPG_DAMAGE = 2;
    private static final int HITS = 2;
    private static final int GROWTH = 1;

    public Maul() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setMagic(GROWTH);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        for (int i = 0; i < HITS; i++)
            addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        AbstractCard self = this;
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                self.baseDamage += magicNumber; //this one is in the middle of being played, not in a pile
                for (CardGroup g : new CardGroup[]{p.hand, p.drawPile, p.discardPile})
                    for (AbstractCard c : g.group)
                        if (c instanceof Maul && c != self) c.baseDamage += magicNumber;
                p.hand.applyPowers();
            }
        });
    }
}
