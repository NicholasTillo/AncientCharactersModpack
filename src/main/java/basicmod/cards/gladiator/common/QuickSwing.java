package basicmod.cards.gladiator.common;

import basicmod.actions.Gladiator.WeaponSwing;
import basicmod.cards.BaseCard;
import basicmod.cards.gladiator.Weapon;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class QuickSwing extends BaseCard {
    public static final String ID = makeID(QuickSwing.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            1
    );

    public QuickSwing() {
        super(ID, info);
        setBlock(4);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new WeaponSwing(p, m, Weapon.current(p), upgraded));
        addToBot(new GainBlockAction(p, p, block));
    }
}
