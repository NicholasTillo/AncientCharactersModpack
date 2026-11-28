package basicmod.cards.gladiator.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.powers.WeakPower;

public class Boast extends BaseCard {
    public static final String ID = makeID(Boast.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.ALL_ENEMY,
            1
    );
    private static final int STRENGTH = 1;
    private static final int WEAK = 3;
    private static final int UPG_WEAK = 1;

    public Boast() {
        super(ID, info);
        setMagic(WEAK, UPG_WEAK);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        for (AbstractMonster mo : AbstractDungeon.getMonsters().monsters) {
            if (mo.isDeadOrEscaped()) continue;
            addToBot(new ApplyPowerAction(mo, p, new StrengthPower(mo, STRENGTH), STRENGTH));
            addToBot(new ApplyPowerAction(mo, p, new WeakPower(mo, magicNumber, false), magicNumber));
        }
    }
}
