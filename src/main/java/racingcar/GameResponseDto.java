package racingcar;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;


// 뭘받아야할까? 승리자 이름들
@Getter

public class GameResponseDto {
    private final List<Car> cars;
    private final int count;
    private final List<Car> winnerCar;
    private final int winningCount;

    public GameResponseDto(Game game){
        this.cars = game.getCars();
        this.count = game.getCount();
        this.winnerCar = game.getWinnerCar();
        this.winningCount =game.getWinningCount();
    }

}
