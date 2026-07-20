package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.dto.RequestDto;

import java.util.Arrays;
import java.util.List;


// 입력을 받아 반환하는 책임
// inputCars : 자동차 이름
// inputPlayCount : 진행 횟수
// userInput : DTO 반환
public final class InputView {
    private static List<String> inputCars(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        String userInputCarNames = Console.readLine(); // 줄 바꿈 문자를 제외 나머지 부분 반환
        return Arrays.stream(userInputCarNames.replace(" ", "").split(",")).toList();
    }

    private static String inputPlayCount(){
        System.out.println("시도할 회수는 몇회인가요?");
        return Console.readLine();
    }

    public static RequestDto userInput (){
        List<String> inputCarNames = inputCars();
        String playCount = inputPlayCount();
        return new RequestDto(inputCarNames, playCount);
    }
}
