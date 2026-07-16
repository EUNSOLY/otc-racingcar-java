package racingcar;

import java.util.ArrayList;
import java.util.Arrays;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Input userInput = new Input();
        // 1. 사용자에게 자동차 이름들과 몇번(n) 게임을 실행할 지 입력을 받는다.
        userInput.userInput();
        String[] carNames = userInput.getCarNames();
        int playCount = userInput.getPlayCount();

        // 2. 자동차 리스트를 생성한다.
        ArrayList<Car> cars = new ArrayList<>();
        for(String name : carNames){
            Car c = new Car(name,0);
            cars.add(c);
        }

        // 3. 입력한 값을 토대로 Player 객체를 생성한다.
        Player player = new Player(cars,playCount);// (자동차 인스턴스, 실행횟수를 생성 시 고정값으로 적용)

        // 4. 게임을 n번 실행하고 n번의 결과를 보여준다.
        player.gamePlay();

        System.out.println("  ");
        // 5. 최종 우승자를 보여준다.
        System.out.println(player.getWinner());

    }
}