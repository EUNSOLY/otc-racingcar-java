package vendingmachine.view;


import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public static String coinInventoryInputPrint() {
        System.out.println(" ");
        System.out.println("자판기가 보유하고 있는 금액을 입력해 주세요.");
        return Console.readLine();
    }

    public static String productInputPrint() {
        System.out.println(" ");
        System.out.println("상품명과 가격, 수량을 입력해 주세요 각 상품은 ';'로 구분합니다. 예시) [콜라,1500,20];[사이다,1000,20]");
        return Console.readLine();
    }

    public static String readInsertedAmount() {
        System.out.println(" ");
        System.out.println("투입 금액을 입력해 주세요.");
        return Console.readLine();
    }

    public static String productUserInputPrint() {
        System.out.println(" ");
        System.out.println("구매할 상품명을 입력해 주세요.");
        return Console.readLine();
    }

}
