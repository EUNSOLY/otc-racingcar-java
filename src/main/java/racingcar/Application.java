package racingcar;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        GameRequestDto gameRequestDto = Input.userInput();

        // 3. 입력한 값을 토대로 Player 객체를 생성한다.

        CameController player = new CameController(gameRequestDto);// (자동차 인스턴스, 실행횟수를 생성 시 고정값으로 적용)

        System.out.println("실행 결과");
        // 4. 게임을 n번 실행하고 n번의 결과를 보여준다.
        player.gamePlay();

        // output 관련해서 1개로 묶어낼수 있을거같음

        // 5. 최종 우승자를 보여준다.
        System.out.println(player.getWinner());

    }
}
