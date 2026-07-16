package racingcar;


public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        Input userInput = new Input();
        // 1. 사용자에게 자동차 이름들과 몇번(n) 게임을 실행할 지 입력을 받는다.
        userInput.userInput();
        String[] carNames = userInput.getCars();
        int playCount = userInput.getPlayCount();
//        System.out.println("메인 영역에서의 입력값입니다. 차동차 이름 : " + Arrays.toString(carNames) + ", 진행 횟수 : " + playCount);
        // 2. 입력한 값을 토대로 Player 객체를 생성한다.(자동차이름, 실행횟수를 생성 시 고정값으로 적용)
        Player player = new Player(carNames,playCount );
        player.gamePlay();
        // 3. 게임을 n번 실행하고 n번의 결과를 보여준다.

        // 4. 최종 우승자를 보여준다.

    }
}