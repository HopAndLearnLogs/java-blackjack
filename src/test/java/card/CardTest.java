package card;

import card.enums.Rank;
import card.enums.Suit;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


public class CardTest {
    @Test
    void ACE_카드는_isAce가_true이다(){
        Card card = new Card(Rank.ACE, Suit.SPADE);

        boolean ace = card.isAce();

        assertThat(ace).isTrue();
    }
}
