package basicmod.powers;

import basicmod.actions.Gladiator.WeaponSwing;
import basicmod.cards.gladiator.WeaponStrikeCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

import static basicmod.BasicMod.makeID;

//Whenever an attack makes you lose HP, Weapon Strike the attacker (once per stack).
//Strikes with a copy of the Counterhit card, so an upgraded Counterhit uses the weapon's upgraded values.
public class CounterhitPower extends BasePower {
    public static final String POWER_ID = makeID(CounterhitPower.class.getSimpleName());

    private WeaponStrikeCard card;

    public CounterhitPower(AbstractCreature owner, int amount, WeaponStrikeCard card) {
        super(POWER_ID, PowerType.BUFF, false, owner, amount);
        this.card = card;
    }

    //ponytail: once any upgraded copy is played, every stack strikes with upgraded values.
    public void useUpgraded(WeaponStrikeCard upgradedCard) {
        card = upgradedCard;
    }

    @Override
    public void wasHPLost(DamageInfo info, int damageAmount) {
        if (damageAmount <= 0 || info.type != DamageInfo.DamageType.NORMAL) return;
        if (!(info.owner instanceof AbstractMonster) || info.owner.isDeadOrEscaped()) return;
        flash();
        for (int i = 0; i < amount; i++)
            addToBot(new WeaponSwing(card, (AbstractMonster) info.owner));
    }

    @Override
    public void updateDescription() {
        description = amount == 1 ? DESCRIPTIONS[0] : DESCRIPTIONS[1] + amount + DESCRIPTIONS[2];
    }
}
