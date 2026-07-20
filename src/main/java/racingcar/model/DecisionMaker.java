package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

// 랜덤 값이 4이상인지 아닌지를 판단하여 boolean을  반환하는 책임
public class DecisionMaker {
    private static final int GO_FORWARD_THRESHOLD = 4;

    public static boolean isGoing(){
        int randomNumber = Randoms.pickNumberInRange(0, 9);
        return randomNumber >= GO_FORWARD_THRESHOLD;
    }

}
