package basicmod.cards.hoarder.uncommon;

import basicmod.actions.Hoarder.MakeScrapAction;
import basicmod.cards.BaseCard;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class EggTimer extends BaseCard {
    public static final String ID = makeID(EggTimer.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            2
    );
    private static final int DAMAGE = 20;
    private static final int UPG_DAMAGE = 5;

    public EggTimer() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
    }

    //Called for cards still in hand at the end of your turn.
    @Override
    public void triggerOnEndOfPlayerTurn() {
        super.triggerOnEndOfPlayerTurn();
        //Queued so the hand is not changed while the game is still going through it.
        addToTop(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                AbstractPlayer p = AbstractDungeon.player;
                if (!p.hand.contains(EggTimer.this)) return;
                //Becomes a Scrap: this card is removed for the rest of combat and a Scrap takes its place.
                p.hand.removeCard(EggTimer.this);
                addToTop(new MakeScrapAction(1));
            }
        });
    }
}
