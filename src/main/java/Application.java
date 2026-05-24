import controller.GameController;
import ui.InputView;
import ui.ResultView;

public class Application {
    public static void main(String[] args){
        GameController gameController = new GameController(new ResultView(), new InputView());
        gameController.run();
    }
}
