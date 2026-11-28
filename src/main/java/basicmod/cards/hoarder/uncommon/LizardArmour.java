package basicmod.cards.hoarder.uncommon;

import basicmod.cards.BaseCard;
import basicmod.cards.hoarder.OnReturnToHand;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.utility.NewQueueCardAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.DexterityPower;

public class LizardArmour extends BaseCard implements OnReturnToHand {
    public static final String ID = makeID(LizardArmour.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );
    private static final int DEX = 2;
    private static final int UPG_DEX = 1;

    public LizardArmour() {
        super(ID, info);
        setMagic(DEX, UPG_DEX);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new DexterityPower(p, magicNumber), magicNumber));
    }

    @Override
    public void onReturnToHand() {
        //Plays itself for free, like Havoc.
        addToBot(new NewQueueCardAction(this, true, false, true));
    }
}
