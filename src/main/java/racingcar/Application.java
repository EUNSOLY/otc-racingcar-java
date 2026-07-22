package racingcar;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Input gameInfo = new Input();
        // 1. 사용자에게 자동차 이름들과 몇번(n) 게임을 실행할 지 입력을 받는다.
        gameInfo.userInput();

        List<String> carNames = gameInfo.getCarNames();
        int playCount = gameInfo.getPlayCount();

        // 2. 자동차 리스트를 생성한다.
        List<Car> cars = carNames.stream()
                .map(name -> new Car(name, 0))
                .toList();

        // 3. 입력한 값을 토대로 Player 객체를 생성한다.
        Player player = new Player(cars, playCount);// (자동차 인스턴스, 실행횟수를 생성 시 고정값으로 적용)

        System.out.println("실행 결과");
        // 4. 게임을 n번 실행하고 n번의 결과를 보여준다.
        player.gamePlay();

        // 5. 최종 우승자를 보여준다.
        System.out.println(player.getWinner());

    }
}
