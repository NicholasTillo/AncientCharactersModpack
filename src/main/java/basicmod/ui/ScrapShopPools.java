package basicmod.ui;

import basicmod.cards.hoarder.crafted.*;

import java.util.LinkedHashMap;

//Everything the Tinkering Tools menu can craft, as card ID -> price in Scrap, in the order shown.
//Every entry is always on the menu and can be crafted any number of times.
public class ScrapShopPools {
    public static final LinkedHashMap<String, Integer> CRAFTS = new LinkedHashMap<>();

    static {
        CRAFTS.put(ScrapDagger.ID, 1);
        CRAFTS.put(ScrapBuckler.ID, 1);
        CRAFTS.put(ShinyScrap.ID, 1);
        CRAFTS.put(Bolt.ID, 2);
        CRAFTS.put(FoulScrap.ID, 2);
        CRAFTS.put(Retrofitting.ID, 2);
        CRAFTS.put(Alot.ID, 3);
        CRAFTS.put(Bomb.ID, 3);
        CRAFTS.put(RegrowingArmour.ID, 3);
        CRAFTS.put(Beam.ID, 4);
        CRAFTS.put(Pleam.ID, 4);
        CRAFTS.put(Grond.ID, 4);
        CRAFTS.put(MechaForm.ID, 5);
    }
}
