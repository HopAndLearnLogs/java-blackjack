package ui;

import java.util.List;
import java.util.stream.Collectors;

import domain.result.GameResult;
import domain.participant.Participant;
import domain.result.ResultJudge;

public class ResultView {
    public void printInitialDeal(List<Participant> participants){
        String playerNames = name(participants);
        System.out.println("딜러와 " + playerNames + "에게 2장을 나누었습니다.");
    }

    public void printAllHands(List<Participant> participants){
        Participant dealer = participants.getFirst();
        printDealerInitialHand(dealer);
        List<Participant> players = participants.subList(1, participants.size());
        for(Participant participant : players){
            printHand(participant);
        }

    }

    public void printHand(Participant participant){
        System.out.println(participant.getName() + "카드: " + participant.handDisplay());
    }

    public void printDealerInitialHand(Participant dealer){
        System.out.println(dealer.getName() + "카드: " + dealer.dealerHandDisplay());
    }

    public void printIsBust(){
        System.out.println("해당 플레이어는 Bust로 더이상 카드를 뽑을 수 없습니다.");
    }

    public void printDealerDraw(){
        System.out.println("딜러는 16이하라 한장의 카드를 더 받았습니다. \n");
    }

    public void printScores(List<Participant> participants){
        for(Participant participant : participants){
            System.out.println(participant.getName() + "카드: " + participant.handDisplay()
            + " - 결과: " + participant.getScore());
        }
    }

    public void printGameResult(List<Participant> participants, ResultJudge judge){
        System.out.println("\n## 최종 승패");
        Participant dealer = participants.getFirst();
        List<Participant> players = participants.subList(1, participants.size());

        printDealerResult(dealer, players, judge);
        printPlayerResult(dealer, players, judge);
    }

    private String name(List<Participant> participants){
        return participants.subList(1, participants.size()).stream()
                .map(Participant::getName)
                .collect(Collectors.joining(", "));
    }

    private void printPlayerResult(Participant dealer, List<Participant> players, ResultJudge judge){
        for(Participant player : players){
            System.out.println(player.getName() + " : " + judge.checkPlayerGameResult(dealer, player).getLabel());
        }
    }

    private void printDealerResult(Participant dealer, List<Participant> players, ResultJudge judge){
        int win = 0;
        int lose = 0;
        GameResult result;
        for(Participant player : players){
            result = judge.checkPlayerGameResult(dealer, player);
            win += result.dealerWinCount();
            lose += result.dealerLoseCount();
        }
        System.out.println(dealer.getName() + " : " + win + "승 " + lose + "패");
    }
}
