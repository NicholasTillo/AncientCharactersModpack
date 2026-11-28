package basicmod.relics;

import basicmod.cards.gladiator.Weapon;
import basicmod.character.TheGladiator;
import basicmod.util.TextureLoader;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.rooms.AbstractRoom;

import static basicmod.BasicMod.makeID;
import static basicmod.BasicMod.relicPath;

//The Gladiator's starter. Explains the weapon system, and its icon shows the equipped weapon:
//images/relics/Arsenal_<WEAPON>.png (e.g. Arsenal_SWORD.png, Arsenal_NONE.png for unarmed).
//Outside combat, or if a weapon has no image, it shows Arsenal.png.
public class Arsenal extends BaseRelic {
    public static final String ID = makeID(Arsenal.class.getSimpleName());

    private Weapon shown; //null = the plain Arsenal image

    public Arsenal() {
        super(ID, "Arsenal", TheGladiator.Meta.CARD_COLOR, RelicTier.STARTER, LandingSound.HEAVY);
    }

    @Override
    public void update() {
        super.update();
        Weapon w = inCombat() ? Weapon.current(AbstractDungeon.player) : null;
        if (w != shown) {
            shown = w;
            if (w == null || !setImage("Arsenal_" + w.name()))
                setImage("Arsenal");
        }
    }

    private static boolean inCombat() {
        return AbstractDungeon.player != null && AbstractDungeon.currMapNode != null
                && AbstractDungeon.getCurrRoom() != null
                && AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT;
    }

    //Returns false if there's no such image. TextureLoader caches, so swapping back and forth is cheap.
    private boolean setImage(String name) {
        Texture t = TextureLoader.getTextureNull(relicPath(name + ".png"), true);
        if (t == null) return false;
        img = t;
        Texture outline = TextureLoader.getTextureNull(relicPath(name + "Outline.png"), true);
        outlineImg = outline != null ? outline : t;
        return true;
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}
