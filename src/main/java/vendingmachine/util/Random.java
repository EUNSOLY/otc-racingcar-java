package vendingmachine.util;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class Random {
    public static int randomCoin(List<Integer> numbers) {
        return Randoms.pickNumberInList(numbers);
    }
}
