package lotto.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lotto.enums.Rank;

import java.util.Map;

@Getter
@RequiredArgsConstructor
public class ResponseDto {
    private final Map<Rank, Integer> lottoResult;
    private final Double rateReturnValue;

}
