package basicmod.cards.hoarder.common;

import basicmod.cards.BaseCard;
import basicmod.actions.Hoarder.MakeScrapAction;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class ScrapCape extends BaseCard {
    public static final String ID = makeID(ScrapCape.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            1
    );
    private static final int BLOCK = 12;
    private static final int UPG_BLOCK = 4;

    public ScrapCape() {
        super(ID, info);
        setBlock(BLOCK, UPG_BLOCK);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, block));
        //Becomes a Scrap: this card is removed for the rest of combat and a Scrap takes its place in the discard pile.
        purgeOnUse = true;
        addToBot(new MakeScrapAction(1, CardGroup.CardGroupType.DISCARD_PILE));
    }
}
