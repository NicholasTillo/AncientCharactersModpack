package basicmod.cards.hoarder;

//Cards that do something when they are milled. Called by MillAction after the card is in the discard pile.
public interface OnMilled {
    void onMilled();
}
