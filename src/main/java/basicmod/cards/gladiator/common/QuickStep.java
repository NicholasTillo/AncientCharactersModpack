package basicmod.cards.gladiator.common;

import basicmod.actions.Gladiator.EquipWeaponAction;
import basicmod.cards.BaseCard;
import basicmod.cards.gladiator.Weapon;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class QuickStep extends BaseCard {
    public static final String ID = makeID(QuickStep.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            0
    );

    public QuickStep() {
        super(ID, info);
        setBlock(8, 3);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new EquipWeaponAction(p, Weapon.NONE));
        addToBot(new GainBlockAction(p, p, block));
    }
}
