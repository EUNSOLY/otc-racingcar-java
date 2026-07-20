package racingcar;

import lombok.Builder;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;

@Builder
@Getter
public class GameRequestDto {
    private final List<Car> cars;
    private final int playCount;

    public static class GameRequestDtoBuilder {
        public GameRequestDtoBuilder cars(String input) {
            List<String> carNames = Arrays.stream(input.replace(" ", "").split(",")).toList();

            this.cars = carNames.stream()
                    .map(carName ->{
                        if(carName.isEmpty() || carName.length() > 5) {
                            throw new IllegalArgumentException("자동차 이름은 5글자 이하만 가능합니다.");
                        }
                        return new Car(carName, 0);
                    }).toList();

            return this;
        }

        public GameRequestDtoBuilder playCount(String count) {
            if (!count.matches("\\d+")) {
                throw new IllegalArgumentException("시도 회수는 숫자로만 입력해주세요.");
            }

            this.playCount = Integer.parseInt(count);
            return this;
        }
    }

}
