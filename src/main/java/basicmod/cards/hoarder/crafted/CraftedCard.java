package basicmod.cards.hoarder.crafted;

import basicmod.cards.BaseCard;
import basicmod.powers.ExpertTinkeringPower;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//A card crafted from Scrap. Expert Tinkering raises all its numbers (damage, Block, magic) by 50% per stack,
//rounded down. The unboosted values are kept so the boost never compounds.
public abstract class CraftedCard extends BaseCard {
    private boolean captured;
    private int rawDamage, rawBlock, rawMagic;

    public CraftedCard(String id, CardStats info) {
        super(id, info);
    }

    private void capture() {
        if (captured) return;
        rawDamage = baseDamage;
        rawBlock = baseBlock;
        rawMagic = baseMagicNumber;
        captured = true;
    }

    private void restore() {
        if (!captured) return;
        baseDamage = rawDamage;
        baseBlock = rawBlock;
        baseMagicNumber = magicNumber = rawMagic;
        captured = false;
    }

    private static int boost(int raw, float factor) {
        return raw > 0 ? (int) (raw * factor) : raw;
    }

    private void applyBoost() {
        capture();
        int stacks = AbstractDungeon.player == null ? 0 : ExpertTinkeringPower.stacks(AbstractDungeon.player);
        float factor = 1f + 0.5f * stacks;
        baseDamage = boost(rawDamage, factor);
        baseBlock = boost(rawBlock, factor);
        baseMagicNumber = magicNumber = boost(rawMagic, factor);
        isMagicNumberModified = baseMagicNumber != rawMagic;
    }

    @Override
    public void applyPowers() {
        applyBoost();
        super.applyPowers();
    }

    @Override
    public void calculateCardDamage(AbstractMonster m) {
        applyBoost();
        super.calculateCardDamage(m);
    }

    //Upgrade and copy from the unboosted values; the boost is put back on the next applyPowers.
    @Override
    public void upgrade() {
        restore();
        super.upgrade();
    }

    @Override
    public AbstractCard makeStatEquivalentCopy() {
        restore();
        return super.makeStatEquivalentCopy();
    }
}
