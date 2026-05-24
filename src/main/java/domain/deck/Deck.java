package domain.deck;

import domain.card.Card;
import domain.card.enums.Rank;
import domain.card.enums.Suit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private final List<Card> cards = new ArrayList<>();

    public Deck() {
        createdDeck();
        shuffle();
    }

    private void createdDeck(){
        for (Suit suit : Suit.values()){
            addCardsBySuit(suit);
        }
    }

    private void addCardsBySuit(Suit suit) {
        for(Rank rank : Rank.values()){
            this.cards.add(new Card(rank, suit));
        }
    }

    public Card firstCard(){
        return cards.get(0);
    }

    public Card draw(){
        if(cards.isEmpty()){
            createdDeck();
            this.shuffle();
        }
        return cards.removeFirst();
    }

    public void shuffle(){
        Collections.shuffle(cards);
    }

    public List<Card> cards(){
        return List.copyOf(cards);
    }
}
