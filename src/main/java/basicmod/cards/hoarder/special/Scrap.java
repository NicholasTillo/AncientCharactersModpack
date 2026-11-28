package basicmod.cards.hoarder.special;

import basicmod.cards.BaseCard;
import basicmod.cards.CustomTags;
import basicmod.powers.ScrapweakPower;
import basicmod.util.CardStats;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;

public class Scrap extends BaseCard {
    public static final String ID = makeID(Scrap.class.getSimpleName());
    private static final CardStats info = new CardStats(
            CardColor.COLORLESS,
            CardType.SKILL,
            CardRarity.SPECIAL,
            CardTarget.NONE,
            -2 //Unplayable
    );

    //Counted by MakeScrapAction. Used by Scrap Cannon.
    public static int madeThisCombat = 0;

    public Scrap() {
        super(ID, info);
        tags.add(CustomTags.SCRAP);
    }

    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        return false;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
    }

    //Scrapweak on enemies can't see draws, so the Scrap tells them.
    @Override
    public void triggerWhenDrawn() {
        for (AbstractMonster mo : AbstractDungeon.getMonsters().monsters) {
            AbstractPower pow = mo.getPower(ScrapweakPower.POWER_ID);
            if (pow instanceof ScrapweakPower && !mo.isDeadOrEscaped())
                ((ScrapweakPower) pow).onScrapDrawn();
        }
    }

    @SpirePatch(clz = AbstractPlayer.class, method = "preBattlePrep")
    public static class ResetCount {
        @SpirePostfixPatch
        public static void Postfix(AbstractPlayer p) {
            madeThisCombat = 0;
        }
    }
}
