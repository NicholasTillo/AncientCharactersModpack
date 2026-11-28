package basicmod.cards.hoarder.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.powers.OverflowingTrashPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class OverflowingTrash extends BaseCard {
    public static final String ID = makeID(OverflowingTrash.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.POWER,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );
    private static final int MILL = 2;
    private static final int UPG_MILL = 1;

    public OverflowingTrash() {
        super(ID, info);
        setMagic(MILL, UPG_MILL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new OverflowingTrashPower(p, magicNumber), magicNumber));
    }
}
