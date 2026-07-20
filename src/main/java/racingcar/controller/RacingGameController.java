package racingcar.controller;

import racingcar.dto.RequestDto;
import racingcar.model.RacingGame;
import racingcar.view.OutputView;


// RacingGame과 OutputView를 순서대로 호출해 게임 흐름을 지휘하는 책임 (판단 로직 없음)
public class RacingGameController {
    private final RacingGame racingGame;

    public RacingGameController(RequestDto requestDto) {
        this.racingGame = new RacingGame(requestDto);
    }


    public void gameStart() {
        for (int i = 0; i < racingGame.getPlayCount(); i++) {
            racingGame.playRound();
            OutputView.roundResult(racingGame.getCars());
        }
        OutputView.winner(racingGame.getWinners());
    }
}
