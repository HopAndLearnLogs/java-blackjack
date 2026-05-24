package domain.participant;

import domain.card.Card;
import domain.hand.Hand;

public abstract class Participant {
    private final String name;
    private final Hand hand = new Hand();

    public Participant(String name){
        this.name = name;
    }

    /***
     * 참가자 역할(딜러, 플레이어)에 맞추어 Bust가 아닌 즉, 카드를 더 받을 수 있는지 확인.
     */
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
