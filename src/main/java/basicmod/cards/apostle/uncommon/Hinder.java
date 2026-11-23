package basicmod.cards.apostle.uncommon;

import basicmod.cards.BaseCard;
import basicmod.cards.CustomTags;
import basicmod.character.CharFar;
import basicmod.powers.DebuffWaxWeakness;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//Block, and Wax Weakness on the target.
public class Hinder extends BaseCard {
    public static final String ID = makeID(Hinder.class.getSimpleName());
    private static final CardStats info = new CardStats(
            CharFar.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.ENEMY,
            2
    );

    public Hinder() {
        super(ID, info);

        setBlock(12, 4);
        setMagic(3);
        tags.add(CustomTags.WAX);
        tags.add(CustomTags.WAX_MAGIC);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, block));
        addToBot(new ApplyPowerAction(m, p, new DebuffWaxWeakness(m, magicNumber), magicNumber));
    }
}
