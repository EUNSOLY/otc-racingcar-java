package racingcar;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        // 게임에 필요한 정보를 받는다.
        GameRequestDto gameRequestDto = Input.userInput();
        System.out.println("실행 결과");
        // 게임을 실행한다.
        GameResponseDto gameResponseDto = GameController.gamePlay(gameRequestDto);
        // output 관련해서 1개로 묶어낼수 있을거같음
        // 최종 우승자를 보여준다.
//        System.out.println(player.getWinner());

    }
}


//Application → InputView → RequestDto → Controller → Service → Domain → Service 반환 → Controller가 ResponseDto 생성 → Application → OutputView