package hand;

import domain.card.Card;
import domain.card.enums.Rank;
import domain.card.enums.Suit;
import domain.hand.Hand;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class HandTest {

    @Test
    void 카드점수의_합계가_21이하면_버스트가_아니다(){
        Hand hand = new Hand();
        Card card1 = new Card(Rank.QUEEN, Suit.SPADE);
        Card card2 = new Card(Rank.QUEEN, Suit.HEART);
        hand.add(card1);
        hand.add(card2);

        boolean bust = hand.isBust();

        assertThat(bust).isFalse();
    }

    @Test
    void 카드점수의_합계가_22이상이면_버스트다(){
        Hand hand = new Hand();
        Card card1 = new Card(Rank.QUEEN, Suit.SPADE);
        Card card2 = new Card(Rank.QUEEN, Suit.HEART);
        Card card3 = new Card(Rank.SIX, Suit.HEART);
        hand.add(card1);
        hand.add(card2);
        hand.add(card3);

        boolean bust = hand.isBust();

        assertThat(bust).isTrue();
    }

    @Test
    void ACE를_11점으로_계산해도_21을_넘지않으면_ACE는_11점으로_계산된다(){
        Hand hand = new Hand();
        Card card1 = new Card(Rank.FIVE, Suit.SPADE);
        Card card2 = new Card(Rank.FIVE, Suit.HEART);
        Card card3 = new Card(Rank.ACE, Suit.HEART);
        hand.add(card1);
        hand.add(card2);
        hand.add(card3);

        int score = hand.score();

        assertThat(score).isEqualTo(21);
    }

    @Test
    void ACE를_제외한_합계가_11이상이면_ACE는_1점으로_계산된다(){
        Hand hand = new Hand();
        Card card1 = new Card(Rank.THREE, Suit.SPADE);
        Card card2 = new Card(Rank.EIGHT, Suit.HEART);
        Card card3 = new Card(Rank.ACE, Suit.HEART);
        hand.add(card1);
        hand.add(card2);
        hand.add(card3);

        int score = hand.score();

        assertThat(score).isEqualTo(12);
    }

    @Test
    void ACE가_여러_장이면_21을_넘지_않는_가장_큰_점수로_계산된다(){
        Hand hand = new Hand();
        Card card1 = new Card(Rank.ACE, Suit.SPADE);
        Card card2 = new Card(Rank.ACE, Suit.HEART);
        Card card3 = new Card(Rank.NINE, Suit.HEART);
        hand.add(card1);
        hand.add(card2);
        hand.add(card3);

        int score = hand.score();

        assertThat(score).isEqualTo(21);
    }

}
