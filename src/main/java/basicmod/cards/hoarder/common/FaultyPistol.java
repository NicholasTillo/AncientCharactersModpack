package basicmod.cards.hoarder.common;

import basicmod.cards.BaseCard;
import basicmod.actions.Hoarder.MakeScrapAction;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class FaultyPistol extends BaseCard {
    public static final String ID = makeID(FaultyPistol.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            1
    );
    private static final int DAMAGE = 14;
    private static final int UPG_DAMAGE = 4;

    public FaultyPistol() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        //Becomes a Scrap: this card is removed for the rest of combat and a Scrap takes its place in the discard pile.
        purgeOnUse = true;
        addToBot(new MakeScrapAction(1, CardGroup.CardGroupType.DISCARD_PILE));
    }
}
