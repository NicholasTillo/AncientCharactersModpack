package basicmod.cards.gladiator.uncommon;

import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.ExhaustAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class ACookingSkill extends BaseCard {
    public static final String ID = makeID(ACookingSkill.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );
    private static final int EXHAUST = 2;
    private static final int HEAL = 5;
    private static final int UPG_HEAL = 2;

    public ACookingSkill() {
        super(ID, info);
        setMagic(HEAL, UPG_HEAL);
        tags.add(CardTags.HEALING); //kept out of random generation, like other healing cards
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ExhaustAction(EXHAUST, false));
        addToBot(new HealAction(p, p, magicNumber));
    }
}
