package racingcar;

import camp.nextstep.edu.missionutils.Console;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

// 3. 입력창
// 입력과 관련 된 것만 책임 질 수 있도록 생각하기
// 필드 : 입력받을 스캐너, 자동차이름들, 플레이할 횟수
// 메서드 : 입력 값 받기, 값 반환 Getter
@Getter
public class Input {
    private final List<String> carNames  = new ArrayList<>();
    private int playCount;

    public void userInput (){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분");
        String userInputCarNames = Console.readLine();// 줄 바꿈 문자를 제외 나머지 부분 반환
        carNames.addAll(Arrays.stream(userInputCarNames.replace(" ", "").split(",")).toList());

        for (String name : this.carNames) {
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5글자 이하만 가능합니다.");
            }
        }

        System.out.println("시도할 회수는 몇회인가요?");
        String userInputCount = Console.readLine();

        if(userInputCount.matches("\\d+")){
            playCount = Integer.parseInt(userInputCount);
        }else{
            throw new IllegalArgumentException("시도 회수는 숫자로만 입력해주세요.");
        }

        System.out.println(" ");
    }
}
