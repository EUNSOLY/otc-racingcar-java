package racingcar;

import lombok.Getter;

import java.util.Scanner;

// 3. 입력창
// 입력과 관련 된 것만 책임 질 수 있도록 생각하기
// 필드 : 입력받을 스캐너, 자동차이름들, 플레이할 횟수
// 메서드 : 입력 값 받기, 값 반환 Getter
@Getter
public class Input {
    private final Scanner sc = new Scanner(System.in);
    private String[] carNames;
    private int playCount;

    public void userInput (){

    }

    public String[] getCars() {
        return new String[]{};
    }
}