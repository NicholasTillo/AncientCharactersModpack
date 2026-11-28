package basicmod.cards.gladiator.rare;

import basicmod.cards.gladiator.WeaponStrikeCard;
import basicmod.character.TheGladiator;
import basicmod.powers.WeaponVersatilityPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//A Power. It extends WeaponStrikeCard so its copies can work out Weapon Strike damage for the power.
public class WeaponVersatility extends WeaponStrikeCard {
    public static final String ID = makeID(WeaponVersatility.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.RARE,
            CardTarget.SELF,
            2
    );

    public WeaponVersatility() {
        super(ID, info);
        setCostUpgrade(1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        WeaponStrikeCard normal = new WeaponVersatility();
        WeaponStrikeCard upgradedCopy = new WeaponVersatility();
        upgradedCopy.upgrade();
        addToBot(new ApplyPowerAction(p, p, new WeaponVersatilityPower(p, 1, normal, upgradedCopy), 1));
    }
}
