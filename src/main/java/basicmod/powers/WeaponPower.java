package basicmod.powers;

import basicmod.cards.gladiator.Weapon;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.UIStrings;

import java.util.ArrayList;

import static basicmod.BasicMod.makeID;

//Shows and holds the equipped weapon(s), oldest first. Normally one; Dual Wield Form allows two.
//Its name and tooltip change with the weapons.
public class WeaponPower extends BasePower {
    public static final String POWER_ID = makeID(WeaponPower.class.getSimpleName());
    private static final UIStrings weaponStrings = CardCrawlGame.languagePack.getUIString(makeID("Weapons"));

    public final ArrayList<Weapon> held = new ArrayList<>();

    public WeaponPower(AbstractCreature owner, Weapon weapon) {
        super(POWER_ID, PowerType.BUFF, false, owner, -1);
        held.add(weapon);
        updateDescription();
    }

    public Weapon newest() {
        return held.get(held.size() - 1);
    }

    //Call after changing held.
    public void changed() {
        flash();
        updateDescription();
    }

    @Override
    public void updateDescription() {
        if (held.isEmpty()) return; //BasePower calls this before the weapon is set
        StringBuilder n = new StringBuilder(), d = new StringBuilder();
        for (Weapon w : held) {
            if (n.length() > 0) {
                n.append(" & ");
                d.append(" NL ");
            }
            n.append(weaponStrings.TEXT_DICT.get(w.name()));
            d.append(weaponStrings.TEXT_DICT.get(w.name() + "_DESC"));
        }
        name = n.toString();
        description = d.toString();
    }
}
