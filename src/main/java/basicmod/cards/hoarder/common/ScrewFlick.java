package basicmod.cards.hoarder.common;

import basicmod.actions.Hoarder.ReturnToHandAction;
import basicmod.cards.BaseCard;
import basicmod.cards.hoarder.OnMilled;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class ScrewFlick extends BaseCard implements OnMilled {
    public static final String ID = makeID(ScrewFlick.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            0
    );
    private static final int DAMAGE = 4;
    private static final int UPG_DAMAGE = 3;

    public ScrewFlick() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
    }

    //Milling is not a discard, so it is handled the same way here.
    @Override
    public void onMilled() {
        triggerOnManualDiscard();
    }

    //Called by card discard effects. Not called when played or discarded at end of turn.
    @Override
    public void triggerOnManualDiscard() {
        //Queued so a discard that is still running (like discarding the whole hand) finishes first.
        addToTop(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                if (AbstractDungeon.player.discardPile.contains(ScrewFlick.this))
                    ReturnToHandAction.returnCard(ScrewFlick.this);
            }
        });
    }
}
