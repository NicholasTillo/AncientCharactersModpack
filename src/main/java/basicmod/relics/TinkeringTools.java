package basicmod.relics;

import basemod.BaseMod;
import basicmod.character.TheHoarder;
import basicmod.ui.ScrapShopScreen;
import com.evacipated.cardcrawl.mod.stslib.relics.ClickableRelic;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import static basicmod.BasicMod.makeID;

//Right-click in combat to open the Scrap shop, the way clicking the merchant opens his shop.
public class TinkeringTools extends BaseRelic implements ClickableRelic {
    public static final String ID = makeID(TinkeringTools.class.getSimpleName());

    public TinkeringTools() {
        super(ID, "TinkeringTools", TheHoarder.Meta.CARD_COLOR, RelicTier.STARTER, LandingSound.CLINK);
    }

    private static ScrapShopScreen screen() {
        return (ScrapShopScreen) BaseMod.getCustomScreen(ScrapShopScreen.Enum.SCRAP_SHOP);
    }

    //Same checks the merchant makes before opening the shop, plus: only in combat, on your turn, not mid-drag.
    @Override
    public void onRightClick() {
        if (AbstractDungeon.isScreenUp || AbstractDungeon.isFadingOut || AbstractDungeon.player.viewingRelics) return;
        if (AbstractDungeon.getCurrRoom() == null || AbstractDungeon.getCurrRoom().phase != AbstractRoom.RoomPhase.COMBAT) return;
        if (AbstractDungeon.actionManager.turnHasEnded || AbstractDungeon.player.isDraggingCard || AbstractDungeon.player.inSingleTargetMode) return;
        flash();
        screen().open();
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}
