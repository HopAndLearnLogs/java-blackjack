package participant;

import card.Card;
import hand.Hand;

public abstract class Participant {
    private final Hand hand = new Hand();

    public abstract boolean canReceiveCard();

    public void receive(Card card){
        this.hand.add(card);
    }

    protected int checkScore(){
        return hand.score();
    }

}
