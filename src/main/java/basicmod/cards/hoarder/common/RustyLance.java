package basicmod.cards.hoarder.common;

import basicmod.cards.BaseCard;
import basicmod.cards.hoarder.OnReturnToHand;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class RustyLance extends BaseCard implements OnReturnToHand {
    public static final String ID = makeID(RustyLance.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.COMMON,
            CardTarget.ENEMY,
            2
    );
    private static final int DAMAGE = 12;
    private static final int UPG_DAMAGE = 4;
    private static final int BLOCK = 4;
    private static final int UPG_BLOCK = 2;

    public RustyLance() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
        setBlock(BLOCK, UPG_BLOCK);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.SLASH_HEAVY));
    }

    @Override
    public void onReturnToHand() {
        applyPowers(); //So Dexterity counts, since this was just in the discard pile.
        addToBot(new GainBlockAction(AbstractDungeon.player, AbstractDungeon.player, block));
    }
}
