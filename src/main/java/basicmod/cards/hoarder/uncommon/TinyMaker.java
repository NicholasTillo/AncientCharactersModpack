package basicmod.cards.hoarder.uncommon;

import basicmod.actions.Hoarder.MillAction;
import basicmod.cards.BaseCard;
import basicmod.cards.hoarder.OnMilled;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;

public class TinyMaker extends BaseCard implements OnMilled {
    public static final String ID = makeID(TinyMaker.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );
    private static final int MILL = 3;
    private static final int WEAK = 1;
    private static final int UPG_WEAK = 1;

    public TinyMaker() {
        super(ID, info);
        setMagic(WEAK, UPG_WEAK);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new MillAction(MILL));
    }

    @Override
    public void onMilled() {
        triggerOnManualDiscard();
    }

    //Called by card discard effects. Not called when played or discarded at end of turn.
    @Override
    public void triggerOnManualDiscard() {
        AbstractPlayer p = AbstractDungeon.player;
        for (AbstractMonster mo : AbstractDungeon.getMonsters().monsters)
            if (!mo.isDeadOrEscaped())
                addToBot(new ApplyPowerAction(mo, p, new WeakPower(mo, magicNumber, false), magicNumber));
    }
}
