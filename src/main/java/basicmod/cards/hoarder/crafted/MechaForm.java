package basicmod.cards.hoarder.crafted;

import basicmod.powers.MechaFormPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//Crafted from Scrap in the Tinkering Tools menu. SPECIAL, so it never shows up as a card reward.
//Upgrading doubles every number; the only way to get it upgraded is Better Merchandise.
public class MechaForm extends CraftedCard {
    public static final String ID = makeID(MechaForm.class.getSimpleName());
    private static final CardStats info = new CardStats(
            CardColor.COLORLESS,
            CardType.POWER,
            CardRarity.SPECIAL,
            CardTarget.SELF,
            3
    );

    public MechaForm() {
        super(ID, info);
        setMagic(2, 2); //multiplier: x2, x4 upgraded (Expert Tinkering boosts it too)
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new MechaFormPower(p, magicNumber), magicNumber));
    }
}
