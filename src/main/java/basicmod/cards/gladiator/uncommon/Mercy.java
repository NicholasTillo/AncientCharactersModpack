package basicmod.cards.gladiator.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.DexterityPower;
import com.megacrit.cardcrawl.powers.StrengthPower;

public class Mercy extends BaseCard {
    public static final String ID = makeID(Mercy.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            2
    );
    private static final int AMOUNT = 2;

    public Mercy() {
        super(ID, info);
        setMagic(AMOUNT);
        setExhaust(true);
        setCostUpgrade(1);
    }

    //Shared with Condemn.
    static boolean belowHalf(AbstractMonster m) {
        return m != null && m.currentHealth * 2 < m.maxHealth;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int amt = belowHalf(m) ? magicNumber * 2 : magicNumber;
        addToBot(new ApplyPowerAction(p, p, new StrengthPower(p, amt), amt));
        addToBot(new ApplyPowerAction(p, p, new DexterityPower(p, amt), amt));
    }
}
