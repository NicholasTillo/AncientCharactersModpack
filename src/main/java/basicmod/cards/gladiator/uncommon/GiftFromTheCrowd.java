package basicmod.cards.gladiator.uncommon;

import basicmod.actions.Gladiator.EquipWeaponAction;
import basicmod.cards.BaseCard;
import basicmod.cards.gladiator.EquipCard;
import basicmod.character.TheGladiator;
import basicmod.util.CardStats;
import com.evacipated.cardcrawl.mod.stslib.actions.common.SelectCardsAction;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;

//Choose an Equip card in your draw pile and equip its weapon. The card stays where it is.
public class GiftFromTheCrowd extends BaseCard {
    public static final String ID = makeID(GiftFromTheCrowd.class.getSimpleName());
    private static final CardStats info = new CardStats(
            TheGladiator.Meta.CARD_COLOR,
            CardType.SKILL,
            CardRarity.UNCOMMON,
            CardTarget.SELF,
            1
    );

    public GiftFromTheCrowd() {
        super(ID, info);
        setCostUpgrade(0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        //Wrapped so the draw pile is read when this resolves.
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                isDone = true;
                if (p.drawPile.group.stream().noneMatch(c -> c instanceof EquipCard)) return;
                addToTop(new SelectCardsAction(p.drawPile.group, 1, cardStrings.EXTENDED_DESCRIPTION[0], false,
                        c -> c instanceof EquipCard, cards -> {
                    for (AbstractCard c : cards)
                        addToTop(new EquipWeaponAction(p, ((EquipCard) c).weapon()));
                }));
            }
        });
    }
}
