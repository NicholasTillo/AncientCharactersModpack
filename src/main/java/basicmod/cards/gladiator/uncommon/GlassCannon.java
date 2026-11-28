package basicmod.cards.gladiator.uncommon;

import basicmod.actions.Gladiator.EquipWeaponAction;
import basicmod.cards.gladiator.EquipCard;
import basicmod.cards.gladiator.Weapon;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//Weapon Strike with the Glass Cannon. If it kills, equip the Glass Cannon; otherwise you drop your weapon
//(the Glass Cannon's own strike does that part). Exhaust.
public class GlassCannon extends EquipCard {
    public static final String ID = makeID(GlassCannon.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1
    );

    public GlassCannon() {
        super(ID, info, Weapon.GLASS_CANNON);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        weaponStrike(m);
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                if (Weapon.killed(m)) addToTop(new EquipWeaponAction(p, Weapon.GLASS_CANNON));
            }
        });
    }
}
