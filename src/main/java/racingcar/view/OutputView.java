package racingcar.view;


import racingcar.model.Car;

import java.util.List;
import java.util.stream.Collectors;

// 결과를 보여주는 책임
// 1. roundResult : 매 회차 결과를 보여준다.
// 2. winner : 최종 우승자를 화면에 보여준다.
public class OutputView {
    public static void roundResult(List<Car> cars) {
        String repeatedChar = "-";
        cars.forEach(car -> System.out.println(car.getName() + " : " + repeatedChar.repeat(car.getCount())));
        System.out.println(" ");
    }

    public static void winner(List<Car> cars) {
        String gameWinner = cars.stream()
                .map(Car::getName).collect(Collectors.joining(", "));
        
        System.out.println("최종 우승자 : " + gameWinner);
    }
}
