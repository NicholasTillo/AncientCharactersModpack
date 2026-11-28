package basicmod.cards.gladiator.uncommon;

import basicmod.actions.Gladiator.EquipWeaponAction;
import basicmod.cards.gladiator.Weapon;
import basicmod.cards.gladiator.WeaponStrikeCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//Weapon Strike every enemy, twice. Weapon effects happen on every hit. Then drop your weapon.
public class ForWrathForRuin extends WeaponStrikeCard {
    public static final String ID = makeID(ForWrathForRuin.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ALL_ENEMY,
            2
    );
    private static final int TIMES = 2;

    public ForWrathForRuin() {
        super(ID, info);
        setMagic(TIMES);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        for (int i = 0; i < magicNumber; i++)
            for (AbstractMonster mo : AbstractDungeon.getMonsters().monsters)
                if (!mo.isDeadOrEscaped()) weaponStrike(mo);
        addToBot(new EquipWeaponAction(p, Weapon.NONE));
    }
}
