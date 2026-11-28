package basicmod.powers;

import basicmod.cards.gladiator.Weapon;
import com.megacrit.cardcrawl.core.AbstractCreature;

import java.util.ArrayList;

import static basicmod.BasicMod.makeID;

//Shows and holds the equipped weapon(s), oldest first. Normally one; Dual Wield Form allows two.
//Its name and tooltip change with the weapons, e.g. "Club & Shield" / "Deal 3 damage. Gain 3 Block."
public class WeaponPower extends BasePower {
    public static final String POWER_ID = makeID(WeaponPower.class.getSimpleName());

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
        //BasePower's constructor calls this before this class's fields exist, so held can still be null here.
        if (held == null || held.isEmpty()) return;
        if (held.size() == 1) {
            Weapon w = held.get(0);
            name = w.displayName();
            description = w.describe(w.damage(false), w.magic(false));
            return;
        }
        StringBuilder n = new StringBuilder(), d = new StringBuilder();
        for (Weapon w : held) {
            if (n.length() > 0) {
                n.append(" & ");
                d.append(" NL ");
            }
            n.append(w.displayName());
            d.append("#y").append(w.displayName().replace(" ", " #y")).append(": ").append(w.describe(w.damage(false), w.magic(false)));
        }
        name = n.toString();
        description = d.toString();
    }
}
