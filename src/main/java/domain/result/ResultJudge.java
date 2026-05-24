package domain.result;

import domain.participant.Participant;

public class ResultJudge {
    public GameResult checkPlayerGameResult(Participant dealer, Participant player){
        if(dealer.isBust())
            return GameResult.WIN;

        if(player.isBust())
            return GameResult.LOSE;

        if(dealer.getScore() > player.getScore())
            return GameResult.LOSE;

        if(dealer.getScore() < player.getScore())
            return GameResult.WIN;

        return GameResult.PUSH;
    }


}
