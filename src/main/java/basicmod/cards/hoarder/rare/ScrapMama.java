package basicmod.cards.hoarder.rare;

import basicmod.cards.BaseCard;
import basicmod.cards.CustomTags;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class ScrapMama extends BaseCard {
    public static final String ID = makeID(ScrapMama.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.RARE,
            CardTarget.ENEMY,
            2
    );
    private static final int PER_SCRAP = 8;
    private static final int UPG_PER_SCRAP = 2;

    public ScrapMama() {
        super(ID, info);
        setDamage(0);
        setMagic(PER_SCRAP, UPG_PER_SCRAP);
    }

    private int scrapInDiscard() {
        return (int) AbstractDungeon.player.discardPile.group.stream().filter(c -> c.hasTag(CustomTags.SCRAP)).count();
    }

    //Same as Trash Blast: one hit, base damage set from the discard pile before Strength etc. are added.
    @Override
    public void applyPowers() {
        baseDamage = magicNumber * scrapInDiscard();
        super.applyPowers();
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        baseDamage = magicNumber * scrapInDiscard();
        super.calculateCardDamage(mo);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
    }
}
