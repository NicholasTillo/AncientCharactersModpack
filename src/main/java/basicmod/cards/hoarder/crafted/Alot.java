package basicmod.cards.hoarder.crafted;

import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.AttackDamageRandomEnemyAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//Crafted from Scrap in the Tinkering Tools menu. SPECIAL, so it never shows up as a card reward.
//Upgrading doubles every number; the only way to get it upgraded is Better Merchandise.
public class Alot extends CraftedCard {
    public static final String ID = makeID(Alot.class.getSimpleName());
    private static final CardStats info = new CardStats(
            CardColor.COLORLESS,
            CardType.ATTACK,
            CardRarity.SPECIAL,
            CardTarget.ALL_ENEMY,
            1
    );

    public Alot() {
        super(ID, info);
        setDamage(12, 12);
        setMagic(3, 3);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        for (int i = 0; i < magicNumber; i++)
            addToBot(new AttackDamageRandomEnemyAction(this, AbstractGameAction.AttackEffect.BLUNT_HEAVY));
    }
}
