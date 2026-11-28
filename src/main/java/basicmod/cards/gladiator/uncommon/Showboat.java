package basicmod.cards.gladiator.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.FrailPower;
import com.megacrit.cardcrawl.powers.StrengthPower;

public class Showboat extends BaseCard {
    public static final String ID = makeID(Showboat.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );
    private static final int FRAIL = 2;
    private static final int STRENGTH = 3;
    private static final int UPG_STRENGTH = 1;

    public Showboat() {
        super(ID, info);
        setMagic(STRENGTH, UPG_STRENGTH);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new FrailPower(p, FRAIL, false), FRAIL));
        addToBot(new ApplyPowerAction(p, p, new StrengthPower(p, magicNumber), magicNumber));
    }
}
