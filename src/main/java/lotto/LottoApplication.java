package lotto;

public class LottoApplication {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        // 전체 흐름 : LottoController

        // 객체 :
        // 1. 로또 :
        // 2. 로또발행기 :
        // 3. inputView :
        // 4.
        // inputView: 사용자한테 구입금액을 입력 받는다.
        // inputView: 사용자한테 지난주 당첨 번호 6개(쉼표로 구분, 중복없는 1 ~ 45 사이 값) 입력 받는다.
        // inputView: 사용자한테 보너스 번호 1개를 입력 받는다. (당첨 번호와 중복 될 수 없음)

        /**
         * Lotto
         * - 필드
         *     상수 : 로또 1장당 금액
         *     상수 : 랜덤 Map
         *     구입 금액
         */
        /**
         * WinningNumber
         * - 필드
         *    당첨번호
         *    보너스 번호
         *
         */

        // -- 발리데이션 영역인데 어디책임일지 생각해보기

        // 사용자가 잘못된 값을 입력할 경우 (IllegalArgumentException 후 종료)
        //  - 구입 금액이 1000원이 아님(즉, n % 1000 = 0이 아님) -->
        //  - 당첨 번호가 6개가 아니거나 범위를 벗어남
        //  - 당첨 번호에 중복이 있음
        //  - 보너스 번호가 당첨 번호와 겹침


        // 구입 금액을 받아 로또를 발행한다. (Class Lotto)
        //    - 로또 번호는 1 ~ 45 숫자 중 중복 없이 6개를 무작위로 뽑아 생성한다. (Class Lotto)
        //    - 발행된 로또 번호는 오름차순으로 정렬한다. (Class Lotto)
        //

        // 발행된 로또를 당첨 번호, 보너스 번호와 비교해서 등수를 계산한다. (Class Calculation - Lotto, WinningNumber 받아서 계산)

        // outputView: 등수별 당첨 개수를 낮은 등수 부터 보여준다.
        // outputView: 총 수익률을 계산해서 보여준다. (계산은 어디 책임일까 - output은 계산된 값을 전달 받음)


    }
}
