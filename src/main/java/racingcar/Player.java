package racingcar;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.*;
import java.util.stream.Collectors;

// 2. 게임 클레스 필드와 메서드 정의
// 게임에 관련 된 것만 책임 질 수 있도록 생각하기
// 필드 : 자동차 리스트, 실행횟수
// 메서드 :  도출, 자동자 전진 실행여부, 우승자 구하기
@RequiredArgsConstructor
@Getter
public class Player {
    private final ArrayList<Car> cars;
    private final int playCount;
    private final Random random = new Random();

    // 조건. 랜덤값이 4이상이면 자동차 전진
    public void gamePlay(){
        for(int i =0; i < playCount; i++){
            System.out.println("게임 " + (i+1) + "회차");
            for(Car c : cars){
                int randomValue = random.nextInt(9); // 0 ~ 9 까지의 무작위 int 값 리턴
                if(randomValue >=4) {
                    if(c.getCount() != 0){
                        System.out.println(c.render());
                    }else{
                        System.out.println(c.emptyRender());
                    }

                    continue;
                }
                c.going();
                System.out.println(c.render());
            }
            System.out.println(" ");
        }

    }

    // 요구사항. 제일 많이 전진한 자동차명을 반환한다. (다중가능)
    public String getWinner(){
        OptionalInt maxCount = cars.stream().mapToInt(Car::getCount).max();
        String winnerCars = cars.stream()
                .filter(c-> c.getCount() == maxCount.getAsInt())
                .map(Car::getName).collect(Collectors.joining(", "));

        return "최종 우승 : " + winnerCars;
    }
}

