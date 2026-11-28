package basicmod.cards.gladiator.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.powers.TauntedPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//If the enemy isn't intending to attack, it now intends to attack you for 10. Exhaust.
public class Taunt extends BaseCard {
    public static final String ID = makeID(Taunt.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            1
    );
    private static final int FORCED_DAMAGE = 10;

    public Taunt() {
        super(ID, info);
        setMagic(FORCED_DAMAGE);
        setExhaust(true);
        setCostUpgrade(0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                if (m.isDeadOrEscaped() || m.getIntentBaseDmg() >= 0) return;
                //Show the attack, keeping its move id so its own move pattern carries on afterwards.
                m.setMove(m.nextMove, AbstractMonster.Intent.ATTACK, magicNumber);
                m.createIntent();
                //Added directly so Artifact can't leave the intent changed but the attack missing.
                m.addPower(new TauntedPower(m, magicNumber));
            }
        });
    }
}
