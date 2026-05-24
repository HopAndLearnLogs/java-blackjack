package ui;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class InputView {
    Scanner scanner = new Scanner(System.in);

    public List<String> inputPlayers(){
        System.out.println("게임에 참여할 사람의 이름을 입력하세요.(쉼표 기준으로 분리)");
        String input = scanner.nextLine();
        return Arrays.stream(input.split(",")).map(String::trim).toList();
    }

    public boolean askHit(String playerName){
        String input;
        do {
            System.out.println(playerName + "는 한장의 카드를 더 받겠습니까?(예는 y, 아니오는 n)");
            input = scanner.nextLine();
        }while(!isValidHitResponse(input));
        return input.trim().equals("y");
    }

    private boolean isValidHitResponse(String response){
        if(response.trim().equals("y")|| response.trim().equals("n")){
            return true;
        }
        return false;
    }
}
