package domain.card;

import domain.card.enums.Rank;
import domain.card.enums.Suit;

public class Card {
    private Rank rank;
    private Suit suit;

    public Card(Rank rank, Suit suit){
        this.rank = rank;
        this.suit = suit;
    }

    public boolean isAce() {
        return this.rank == Rank.ACE;
    }

    public int score(){
        return this.rank.getScore();
    }

    public String displayName(){
        return rank.getName() + suit.getName();
    }
}
