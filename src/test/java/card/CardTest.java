package card;

import domain.card.Card;
import domain.card.enums.Rank;
import domain.card.enums.Suit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

import static org.assertj.core.api.Assertions.assertThat;


public class CardTest {
    @Test
    void ACE_카드는_isAce가_true이다(){
        Card card = new Card(Rank.ACE, Suit.SPADE);

        boolean ace = card.isAce();

        assertThat(ace).isTrue();
    }

    @ParameterizedTest
    @EnumSource(value = Rank.class, names = {"JACK", "QUEEN", "KING"})
    void JQK_카드는_10점으로_처리된다(Rank rank){
        Card card = new Card(rank, Suit.SPADE);

        int score = card.score();

        assertThat(score).isEqualTo(10);
    }

    @ParameterizedTest
    @CsvSource({
            "TWO, 2", "THREE, 3", "FOUR, 4", "FIVE, 5", "SIX, 6",
            "SEVEN, 7", "EIGHT, 8", "NINE, 9", "TEN, 10"
    })
    void 숫자_카드는_숫자_그대로_점수가_처리된다(Rank rank, int expectedScore) {
        Card card = new Card(rank, Suit.SPADE);

        assertThat(card.score()).isEqualTo(expectedScore);
    }
}
