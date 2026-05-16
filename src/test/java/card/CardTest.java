package card;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


public class CardTest {
    @Test
    void ACE_카드는_isAce가_true이다(){
        Card card = new Card(ACE, CLOVER);

        boolean ace = card.isAce();

        assertThat(ace).isTrue();
    }
}
