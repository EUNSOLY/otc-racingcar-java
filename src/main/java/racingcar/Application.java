package racingcar;

import racingcar.controller.RacingGameController;
import racingcar.dto.RequestDto;
import racingcar.view.InputView;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        RequestDto requestDto = InputView.userInput();

        RacingGameController racingGameController = new RacingGameController(requestDto);
        racingGameController.gameStart();
    }
}
