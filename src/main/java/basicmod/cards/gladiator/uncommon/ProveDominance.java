package basicmod.cards.gladiator.uncommon;

import basicmod.actions.Gladiator.EquipWeaponAction;
import basicmod.cards.BaseCard;
import basicmod.cards.gladiator.Weapon;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.StrengthPower;

public class ProveDominance extends BaseCard {
    public static final String ID = makeID(ProveDominance.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            0
    );
    private static final int ENERGY = 1;
    private static final int STRENGTH = 1;
    private static final int UPG_STRENGTH = 1;

    public ProveDominance() {
        super(ID, info);
        setMagic(STRENGTH, UPG_STRENGTH);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainEnergyAction(ENERGY));
        addToBot(new EquipWeaponAction(p, Weapon.NONE));
        addToBot(new ApplyPowerAction(p, p, new StrengthPower(p, magicNumber), magicNumber));
    }
}
