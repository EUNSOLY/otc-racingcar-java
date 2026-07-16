package racingcar;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

// 2. 게임 클레스 필드와 메서드 정의
// 게임에 관련 된 것만 책임 질 수 있도록 생각하기
// 필드 : 자동차 리스트, 실행횟수, 우승 자동차 ',' 구분자로 갖고있기
// 메서드 :  도출, 자동자 전진 실행여부, 우승자 구하기
@RequiredArgsConstructor
@Getter
public class Player {
    private final String[] cars;
    private final int playCount;
    private String finalCar;


    public void gamePlay(){
        // 조건 랜덤값을 가져와서 9 이상이면 car.going() 실행?

    }

}