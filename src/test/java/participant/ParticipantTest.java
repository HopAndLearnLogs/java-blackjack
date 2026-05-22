package participant;

import card.Card;
import card.enums.Rank;
import card.enums.Suit;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class ParticipantTest {

    @Test
    void 딜러는_현재_들고있는_카드의_합계가_16이하이면_카드를_지급받는다(){
        Participant dealer = new Dealer();
        Card card = new Card(Rank.ACE, Suit.CLUB);
        Card card2 = new Card(Rank.QUEEN, Suit.CLUB);
        dealer.receive(card);
        dealer.receive(card2);
        int beforeCardCount = dealer.getHandCount();

        dealer.check();

        assertThat(dealer.getHand()).isEqualTo(beforeCardCount+1);
    }

    @Test
    void 플레이어는_Hit시_카드를_한_장_지급받는다(){
        Participant player = new Player();
        int beforeCardCount = player.getHandCount();

        player.hit();

        assertThat(player.getHand()).isEqualTo(beforeCardCount+1);
    }

    @Test
    void 플레이어는_Stand시_카드를_더이상_지급받지_않는다(){
        Participant player = new Player();
        int beforeCardCount = player.getHandCount();

        player.stand();

        assertThat(player.getHandCount()).isEqualTo(beforeCardCount);
    }

}
