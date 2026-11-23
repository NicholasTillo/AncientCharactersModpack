package basicmod.cards.gladiator.common;

import basicmod.actions.Gladiator.WeaponSwing;
import basicmod.cards.BaseCard;
import basicmod.cards.gladiator.Weapon;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class TipTap extends BaseCard {
    public static final String ID = makeID(TipTap.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            1
    );

    public TipTap() {
        super(ID, info);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        Weapon weapon = Weapon.current(p);
        addToBot(new WeaponSwing(p, m, weapon, upgraded, true));
        addToBot(new WeaponSwing(p, m, weapon, upgraded, true));
    }
}
