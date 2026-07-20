package racingcar;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Getter
@RequiredArgsConstructor
public class Game {
    private final List<Car> cars;
    private final int count;
    private final List<Car> winnerCar = new ArrayList<>();
    private int winningCount;

    public Game(GameRequestDto gameRequestDto){
        this.cars = gameRequestDto.getCars();
        this.count = gameRequestDto.getPlayCount();
    }

    public GameResponseDto play(){
        for(int i =0; i < this.count; i++){
            this.round();
            this.calculate();
            this.checkpoint();
        }
        return new GameResponseDto(this);
    };

    private void round(){
        for(Car car : this.cars){
            car.randomGoing();
        }
    };
    private void checkpoint(){
        for (Car car : this.cars){
            String str = "-";
            String resultCount = str.repeat(car.getCount());
            System.out.println(car.getName() + " : " + resultCount);
        }
        System.out.println(" ");
    }

    private void calculate(){
//        this.cars.stream().map()
        //
    }
}
