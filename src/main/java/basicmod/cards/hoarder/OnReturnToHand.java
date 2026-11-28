package basicmod.cards.hoarder;

//Cards that do something when they are returned from the discard pile to the hand.
//Only triggers through ReturnToHandAction, so every Hoarder return effect should go through it.
public interface OnReturnToHand {
    void onReturnToHand();
}
