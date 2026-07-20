package racingcar.model;


import lombok.Getter;
import racingcar.dto.RequestDto;

import java.util.List;

// 경기에 필요한 필드를 갖고있고 (자동차들, 진행횟수)
// 필드를 핸들링하는 메서드만을 갖고있는 책임
@Getter
public class RacingGame {
    private final List<Car> cars;
    private final int playCount;

    public RacingGame(RequestDto dto) {
        if (!this.validationPlayCount(dto.getPlayCount())) {
            throw new IllegalArgumentException("횟수는 1 이상의 숫자로 입력해주시길 바랍니다.");
        }

        this.cars = dto.getCarNames().stream().map(Car::new).toList();
        this.playCount = Integer.parseInt(dto.getPlayCount());
    }

    public void playRound() {
        cars.forEach(car -> car.going(DecisionMaker.isGoing()));
    }


    public List<Car> getWinners() {
        int winnerCount = cars.stream().mapToInt(Car::getCount).max().orElseThrow(() -> new IllegalArgumentException("우승자가 없습니다. 다시 시도해주세요."));
        return cars.stream().filter(car -> car.getCount() >= winnerCount).toList();
    }
    
    private boolean validationPlayCount(String playCount) {
        return playCount.matches("\\d+") && Integer.parseInt(playCount) >= 1;
    }

}
