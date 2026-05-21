package deck;

import card.Card;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class DeckTest {

    @Test
    void 카드를_뽑으면_첫_번째_카드를_반환한다(){
        Deck deck = new Deck();
        Card firstCard = deck.fristCard();
        Card card = deck.draw();

        assertThat(card).isNotEqualTo(firstCard);
    }

    @Test
    void 카드를_섞으면_카드의_구성은_같고_순서는_달라진다(){
        Deck deck = new Deck();
        Deck beforeShuffle = deck;

        deck.shuffle();

        assertThat(deck).containsExactlyInAnyOrderElementsOf(beforeShuffle);
        assertThat(deck).isNotEqualTo(beforeShuffle);
    }

    @Test
    void 더이상_뽑을_수_있는_카드가_없다면_새로운_덱을_준비한다(){
        Deck deck = new Deck();
        for(int i = 0; i < 52; i++){
            deck.draw();
        }

        Card card = deck.draw();

        assertThat(card).isNotNull();
    }
}
