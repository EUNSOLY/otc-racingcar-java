package racingcar.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.util.List;

// 게임에 필요한 데이터를 그룹화 책임
@Getter
@ToString
@AllArgsConstructor
public class RequestDto {
    private final List<String> carNames;
    private final String playCount;
}
