package domain.participant;

import domain.card.Card;
import domain.hand.Hand;

public abstract class Participant {
    private final String name;
    private final Hand hand = new Hand();

    public Participant(String name){
        this.name = name;
    }

    public abstract boolean canReceiveCard();

    public void receive(Card card){
        this.hand.add(card);
    }

    public String getName(){
        return this.name;
    }

    public String handDisplay(){
        return hand.displayCards();
    }

    public String dealerHandDisplay(){
        return hand.displayFirstCard();
    }

    public int getScore(){
        return hand.score();
    }

    public boolean isBust(){
        return hand.isBust();
    }

    protected int checkScore(){
        return hand.score();
    }

}
