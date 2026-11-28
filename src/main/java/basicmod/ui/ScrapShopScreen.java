package basicmod.ui;

import basemod.BaseMod;
import basemod.abstracts.CustomScreen;
import basicmod.cards.CustomTags;
import basicmod.powers.BetterMerchandisePower;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.SpireEnum;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.helpers.ImageMaster;
import com.megacrit.cardcrawl.helpers.input.InputHelper;
import com.megacrit.cardcrawl.localization.UIStrings;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndAddToDiscardEffect;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndAddToHandEffect;

import java.util.ArrayList;
import java.util.Map;

import static basicmod.BasicMod.makeID;

//The Tinkering Tools crafting menu. Uses the merchant's rug and look, but shows every craftable card
//(ScrapShopPools.CRAFTS) in rows that fit the screen. Clicking a card pays its price in Scrap from your hand
//and puts a copy into your hand for this combat. Cards never sell out. With Better Merchandise they arrive upgraded.
public class ScrapShopScreen extends CustomScreen {
    public static class Enum {
        @SpireEnum public static AbstractDungeon.CurrentScreen SCRAP_SHOP;
    }

    private static final UIStrings uiStrings = CardCrawlGame.languagePack.getUIString(makeID("ScrapShop"));
    public static final String[] TEXT = uiStrings.TEXT;

    private static final int PER_ROW = 7;
    private static final float CARD_SCALE = 0.6f;
    private static final float HOVER_SCALE = 0.9f;
    private static final float GAP_X = 40f * Settings.scale;
    //Same row heights as the merchant's two card rows; more rows would spread between these.
    private static final float TOP_ROW_Y = 760f * Settings.yScale;
    private static final float BOTTOM_ROW_Y = 337f * Settings.yScale;

    private static Texture rugImg;
    //ponytail: gold icon tinted grey stands in for a Scrap icon; swap in a real texture when there is art.
    private static final Color SCRAP_ICON_TINT = new Color(0.65f, 0.65f, 0.7f, 1f);

    private final ArrayList<AbstractCard> cards = new ArrayList<>();
    private boolean shownUpgraded;
    private float rugY;

    @Override
    public AbstractDungeon.CurrentScreen curScreen() {
        return Enum.SCRAP_SHOP;
    }

    //The cards on show are display copies with their price set; crafting adds a fresh copy to hand.
    private void buildCards() {
        cards.clear();
        shownUpgraded = merchandise();
        for (Map.Entry<String, Integer> e : ScrapShopPools.CRAFTS.entrySet()) {
            AbstractCard c = CardLibrary.getCard(e.getKey()).makeCopy();
            if (shownUpgraded) c.upgrade();
            c.price = e.getValue();
            cards.add(c);
        }
    }

    private static boolean merchandise() {
        return AbstractDungeon.player != null && AbstractDungeon.player.hasPower(BetterMerchandisePower.POWER_ID);
    }

    public static int scrapInHand() {
        return (int) AbstractDungeon.player.hand.group.stream().filter(c -> c.hasTag(CustomTags.SCRAP)).count();
    }

    //ponytail: spent Scrap is Exhausted (so Exhaust synergies see it); change to a silent removal if that's not wanted.
    private static void spendScrap(int amount) {
        AbstractPlayer p = AbstractDungeon.player;
        for (AbstractCard c : new ArrayList<>(p.hand.group)) {
            if (amount <= 0) break;
            if (c.hasTag(CustomTags.SCRAP)) {
                p.hand.moveToExhaustPile(c);
                amount--;
            }
        }
        p.hand.refreshHandLayout();
    }

    //Same opening steps as the merchant's ShopScreen.open, minus the merchant.
    public void open() {
        if (rugImg == null) rugImg = ImageMaster.loadImage("images/npcs/rug/eng.png");
        if (cards.isEmpty() || shownUpgraded != merchandise()) buildCards();
        CardCrawlGame.sound.play("SHOP_OPEN");
        AbstractDungeon.isScreenUp = true;
        AbstractDungeon.screen = curScreen();
        AbstractDungeon.overlayMenu.proceedButton.hide();
        AbstractDungeon.overlayMenu.showBlackScreen();
        AbstractDungeon.overlayMenu.cancelButton.show(TEXT[0]);
        rugY = Settings.HEIGHT;
        placeCards(true);
    }

    @Override
    public void reopen() {
        AbstractDungeon.screen = curScreen();
        AbstractDungeon.isScreenUp = true;
        AbstractDungeon.overlayMenu.showBlackScreen();
        AbstractDungeon.overlayMenu.cancelButton.show(TEXT[0]);
    }

    @Override
    public void close() {
        genericScreenOverlayReset();
        AbstractDungeon.overlayMenu.cancelButton.hide();
        AbstractDungeon.overlayMenu.hideBlackScreen();
    }

    @Override
    public void openingSettings() {
        AbstractDungeon.previousScreen = curScreen();
    }

    @Override
    public void openingDeck() {
        AbstractDungeon.previousScreen = curScreen();
    }

    private static float rowY(int row, int rows) {
        if (rows <= 1) return (TOP_ROW_Y + BOTTOM_ROW_Y) / 2f;
        return TOP_ROW_Y - (TOP_ROW_Y - BOTTOM_ROW_Y) * row / (rows - 1);
    }

    //Rows of up to PER_ROW, each row centred. snap = jump straight there (cards start above the screen and slide in with the rug).
    private void placeCards(boolean snap) {
        int rows = (cards.size() + PER_ROW - 1) / PER_ROW;
        float step = AbstractCard.IMG_WIDTH * CARD_SCALE + GAP_X;
        for (int i = 0; i < cards.size(); i++) {
            int row = i / PER_ROW;
            int inRow = Math.min(PER_ROW, cards.size() - row * PER_ROW);
            AbstractCard c = cards.get(i);
            c.target_x = Settings.WIDTH / 2f + (i % PER_ROW - (inRow - 1) / 2f) * step;
            c.target_y = rugY + rowY(row, rows);
            if (snap) {
                c.current_x = c.target_x;
                c.current_y = 9999f * Settings.scale;
                c.drawScale = c.targetDrawScale = CARD_SCALE;
            }
        }
    }

    @Override
    public void update() {
        //Rug slides down from the top, same speed as the shop.
        rugY = MathUtils.lerp(rugY, Settings.HEIGHT / 2f - 540f * Settings.yScale, Gdx.graphics.getDeltaTime() * 5f);
        if (Math.abs(rugY) < 0.5f) rugY = 0f;
        placeCards(false);

        for (AbstractCard c : cards) {
            c.applyPowers(); //show Expert Tinkering's boost and Strength etc., like a card in hand
            c.update();
            c.updateHoverLogic();
            c.targetDrawScale = c.hb.hovered ? HOVER_SCALE : CARD_SCALE;
            if (c.hb.hovered && InputHelper.justClickedLeft) {
                InputHelper.justClickedLeft = false;
                craft(c);
            }
        }
    }

    private static void craft(AbstractCard shown) {
        if (scrapInHand() < shown.price) {
            CardCrawlGame.sound.play("UI_CLICK_2");
            return;
        }
        spendScrap(shown.price);
        CardCrawlGame.sound.play("SHOP_PURCHASE");
        AbstractCard made = shown.makeCopy();
        if (merchandise()) made.upgrade();
        //Top-level effects keep running while this screen is open; regular actions wait until it closes.
        if (AbstractDungeon.player.hand.size() < BaseMod.MAX_HAND_SIZE)
            AbstractDungeon.topLevelEffects.add(new ShowCardAndAddToHandEffect(made));
        else
            AbstractDungeon.topLevelEffects.add(new ShowCardAndAddToDiscardEffect(made));
    }

    @Override
    public void render(SpriteBatch sb) {
        sb.setColor(Color.WHITE);
        sb.draw(rugImg, 0f, rugY, Settings.WIDTH, Settings.HEIGHT);
        int scrap = scrapInHand();

        AbstractCard hovered = null;
        for (AbstractCard c : cards) {
            if (c.hb.hovered) hovered = c;
            else renderCard(sb, c, scrap);
        }
        if (hovered != null) { //drawn last so it sits on top of its neighbours
            renderCard(sb, hovered, scrap);
            hovered.renderCardTip(sb);
        }

        //Scrap available, where the shop would show your gold.
        FontHelper.renderFontCentered(sb, FontHelper.tipHeaderFont, TEXT[1] + scrap, Settings.WIDTH / 2f, rugY + 970f * Settings.yScale, Settings.GOLD_COLOR);
    }

    //Price sits just under the card and moves down as the card grows.
    private static void renderCard(SpriteBatch sb, AbstractCard c, int scrap) {
        c.render(sb);
        float w = ImageMaster.UI_GOLD.getWidth() * Settings.scale * 0.8f;
        float y = c.current_y - AbstractCard.IMG_HEIGHT * c.drawScale / 2f - w * 0.8f;
        sb.setColor(SCRAP_ICON_TINT);
        sb.draw(ImageMaster.UI_GOLD, c.current_x - w, y - w / 2f, w, w);
        sb.setColor(Color.WHITE);
        Color color = c.price > scrap ? Color.SALMON.cpy() : Color.WHITE.cpy();
        FontHelper.renderFontLeftTopAligned(sb, FontHelper.tipHeaderFont, Integer.toString(c.price), c.current_x + 4f * Settings.scale, y + w / 3f, color);
    }
}
