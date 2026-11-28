package basicmod.cards.gladiator.common;

import basicmod.actions.Gladiator.EquipWeaponAction;
import basicmod.cards.BaseCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class Mlep extends BaseCard {
    public static final String ID = makeID(Mlep.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.COMMON,
            CardTarget.SELF,
            2
    );
    private static final int BLOCK = 16;
    private static final int UPG_BLOCK = 4;
    private static final int BONUS = 6;
    private static final int UPG_BONUS = 2;

    public Mlep() {
        super(ID, info);
        setBlock(BLOCK, UPG_BLOCK);
        setMagic(BONUS, UPG_BONUS);
    }

    @Override
    public void triggerOnGlowCheck() {
        glowColor = EquipWeaponAction.swappedThisTurn() ? GOLD_BORDER_GLOW_COLOR.cpy() : BLUE_BORDER_GLOW_COLOR.cpy();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int total = block;
        if (EquipWeaponAction.swappedThisTurn()) total += magicNumber;
        addToBot(new GainBlockAction(p, p, total));
    }
}
