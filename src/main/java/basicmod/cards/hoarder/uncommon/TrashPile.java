package basicmod.cards.hoarder.uncommon;

import basicmod.cards.BaseCard;
import basicmod.cards.hoarder.OnReturnToHand;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class TrashPile extends BaseCard implements OnReturnToHand {
    public static final String ID = makeID(TrashPile.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.NONE,
            -2 //Unplayable
    );
    private static final int BLOCK = 12;
    private static final int UPG_BLOCK = 4;

    public TrashPile() {
        super(ID, info);
        setBlock(BLOCK, UPG_BLOCK);
    }

    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        return false;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
    }

    @Override
    public void onReturnToHand() {
        applyPowers(); //So Dexterity counts, since this was just in the discard pile.
        addToBot(new GainBlockAction(AbstractDungeon.player, AbstractDungeon.player, block));
    }
}
