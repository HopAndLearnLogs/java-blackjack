package domain.hand;

import domain.card.Card;

import java.util.ArrayList;
import java.util.List;

public class Hand {
    private final List<Card> cards = new ArrayList<>();

    public void add(Card card) {
        cards.add(card);
    }

    public int score() {
        int score = basicScore();
        int aceCount = aceCount();

        return bestScore(score, aceCount);
    }

    public boolean isBust() {
        return score() > 21;
    }

    private int basicScore() {
        int score = 0;
        for (Card card : cards) {
            score += card.score();
        }
        return score;
    }

    private int aceCount() {
        return (int) cards.stream().filter(Card::isAce).count();
    }

    private int bestScore(int score, int aceCount) {
        while (aceCount > 0 && score + 10 <= 21) {
            score += 10;
            aceCount--;
        }
        return score;
    }
}
