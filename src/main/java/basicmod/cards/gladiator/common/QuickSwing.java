package basicmod.cards.gladiator.common;

import basicmod.cards.gladiator.WeaponStrikeCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class QuickSwing extends WeaponStrikeCard {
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
        weaponStrike(m);
        addToBot(new GainBlockAction(p, p, block));
    }
}
