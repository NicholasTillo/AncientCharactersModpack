package basicmod.cards.gladiator.uncommon;

import basicmod.cards.gladiator.WeaponStrikeCard;
import basicmod.character.TheGladiator;
import basicmod.powers.CounterhitPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;

//A Power that Weapon Strikes back. It extends WeaponStrikeCard so !D! shows the current weapon's damage
//and an upgraded copy strikes with the weapon's upgraded values.
public class Counterhit extends WeaponStrikeCard {
    public static final String ID = makeID(Counterhit.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public Counterhit() {
        super(ID, info);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        WeaponStrikeCard copy = (WeaponStrikeCard) makeStatEquivalentCopy();
        AbstractPower existing = p.getPower(CounterhitPower.POWER_ID);
        if (upgraded && existing instanceof CounterhitPower) ((CounterhitPower) existing).useUpgraded(copy);
        addToBot(new ApplyPowerAction(p, p, new CounterhitPower(p, 1, copy), 1));
    }
}
