package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
import lombok.Getter;
import lombok.ToString;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@ToString
public class Lotto {
    private final static int LOTTO_COUNT = 6;
    @Getter
    private final List<Integer> lotto;

    public Lotto() {
        this.lotto = this.createLotto();
    }

    // 추가: 외부에서 번호 받아서 생성 (테스트용)
    public Lotto(List<Integer> numbers) {
        this.lotto = numbers.stream().sorted().toList();
    }
    
    private List<Integer> createLotto() {
        Set<Integer> lottoSet = new HashSet<>();
        while (lottoSet.size() < LOTTO_COUNT) {
            int randomValue = Randoms.pickNumberInRange(1, 45);
            lottoSet.add(randomValue);
        }

        return lottoSet.stream().sorted(Comparator.comparingInt(o -> o)).toList();
    }


}
