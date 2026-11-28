package basicmod.cards.hoarder.rare;

import basicmod.cards.BaseCard;
import basicmod.cards.hoarder.OnReturnToHand;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//misc holds the permanent bonus, like Ritual Dagger. It's saved with the deck.
public class RefinedTrash extends BaseCard implements OnReturnToHand {
    public static final String ID = makeID(RefinedTrash.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.RARE,
            CardTarget.ENEMY,
            2
    );
    private static final int DAMAGE = 4;
    private static final int UPG_DAMAGE = 2;
    private static final int GROWTH = 1;

    public RefinedTrash() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setMagic(GROWTH);
    }

    private void refreshBaseDamage() {
        baseDamage = (upgraded ? DAMAGE + UPG_DAMAGE : DAMAGE) + misc;
    }

    //ponytail: the deck screen shows the bonus only after the card has been in a combat once this session; fix with a load hook if it matters.
    @Override
    public void applyPowers() {
        refreshBaseDamage();
        super.applyPowers();
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        refreshBaseDamage();
        super.calculateCardDamage(mo);
    }

    @Override
    public void onReturnToHand() {
        misc += magicNumber;
        applyPowers();
        for (AbstractCard c : AbstractDungeon.player.masterDeck.group) {
            if (c.uuid.equals(uuid)) {
                c.misc += magicNumber;
                ((RefinedTrash) c).refreshBaseDamage();
            }
        }
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
    }
}
