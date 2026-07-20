package racingcar;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.*;

// 2. 게임 클레스 필드와 메서드 정의
// 게임에 관련 된 것만 책임 질 수 있도록 생각하기
// 필드 : 자동차 리스트, 실행횟수
// 메서드 :  도출, 자동자 전진 실행여부, 우승자 구하기
@RequiredArgsConstructor
@Getter
public class GameController {
    // 조건. 랜덤값이 4이상이면 자동차 전진
    public static GameResponseDto gamePlay(GameRequestDto gameRequestDto){
        Game game = new Game(gameRequestDto);
//        Game game = new Game();
//        return  game.play(gameRequestDto);
        return  game.play();
    }

    // 요구사항. 제일 많이 전진한 자동차명을 반환한다. (다중가능)
    private String getWinner(){
//        int maxCount = cars.stream().mapToInt(Car::getCount).max().orElse(0);
//        String winnerCars = cars.stream()
//                .filter(c-> c.getCount() == maxCount)
//                .map(Car::getName).collect(Collectors.joining(", "));

        return "최종 우승 : " + "winnerCars";
    }
}


