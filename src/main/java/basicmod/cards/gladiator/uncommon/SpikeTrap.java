package basicmod.cards.gladiator.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.powers.TrapPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;

public class SpikeTrap extends BaseCard {
    public static final String ID = makeID(SpikeTrap.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            2
    );
    private static final int WEAK = 2;
    private static final int TRAP = 10;
    private static final int UPG_TRAP = 4;

    public SpikeTrap() {
        super(ID, info);
        setMagic(TRAP, UPG_TRAP);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(m, p, new WeakPower(m, WEAK, false), WEAK));
        addToBot(new ApplyPowerAction(m, p, new TrapPower(m, p, magicNumber), magicNumber));
    }
}
