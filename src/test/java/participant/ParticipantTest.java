package participant;

import domain.card.Card;
import domain.card.enums.Rank;
import domain.card.enums.Suit;
import domain.participant.Dealer;
import domain.participant.Participant;
import domain.participant.Player;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class ParticipantTest {

    @Test
    void 딜러는_현재_들고있는_카드의_합계가_16이하이면_canReceiveCard가_true이다(){
        Participant dealer = new Dealer("딜러");
        Card card = new Card(Rank.TWO, Suit.CLUB);
        Card card2 = new Card(Rank.QUEEN, Suit.CLUB);
        dealer.receive(card);
        dealer.receive(card2);

        boolean hit = dealer.canReceiveCard();

        assertThat(hit).isTrue();
    }

    @Test
    void 플레이어는_현재_들고있는_카드의_합계가_21미만이면_canReceiveCard가_true이다(){
        Participant player = new Player("player1");
        Card card = new Card(Rank.TWO, Suit.CLUB);
        Card card2 = new Card(Rank.QUEEN, Suit.CLUB);
        player.receive(card);
        player.receive(card2);

        boolean hit = player.canReceiveCard();

        assertThat(hit).isTrue();
    }



}
