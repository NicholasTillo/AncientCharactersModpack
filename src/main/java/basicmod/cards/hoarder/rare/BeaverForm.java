package basicmod.cards.hoarder.rare;

import basicmod.cards.BaseCard;
import basicmod.cards.CustomTags;
import basicmod.character.TheHoarder;
import basicmod.util.CardStats;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

public class BeaverForm extends BaseCard {
    public static final String ID = makeID(BeaverForm.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheHoarder.Meta.CARD_COLOR,
            CardType.ATTACK,
            CardRarity.RARE,
            CardTarget.ENEMY,
            0
    );
    private static final int DAMAGE = 12;
    private static final int UPG_DAMAGE = 4;

    public BeaverForm() {
        super(ID, info);
        setDamage(DAMAGE, UPG_DAMAGE);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, DamageInfo.DamageType.NORMAL), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        //After the damage, each Scrap in hand becomes a fresh Beaver Form, upgraded if this one is.
        boolean up = upgraded;
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                for (int i = 0; i < p.hand.group.size(); i++) {
                    AbstractCard old = p.hand.group.get(i);
                    if (!old.hasTag(CustomTags.SCRAP)) continue;
                    AbstractCard beaver = new BeaverForm();
                    if (up) beaver.upgrade();
                    beaver.current_x = old.current_x;
                    beaver.current_y = old.current_y;
                    p.hand.group.set(i, beaver);
                }
                p.hand.refreshHandLayout();
                p.hand.applyPowers();
            }
        });
    }
}
