package racingcar;

import lombok.AllArgsConstructor;
import lombok.Getter;

// 1. 자동차 클레스 필드와 메서드 정의
// 자동차에 관련 된 것만 책임 질 수 있도록 생각하기
// 필드 : 자동차명, 자동차가 움직인 횟수
// 메서드 : 전진, 스탑(?)
@AllArgsConstructor
@Getter
public class Car {
    private final String name;
    private int count;

    public void going(){
        this.count++;
    }

    public String render(){
        if(this.count == 0){
            return this.name + " : ";
        }else{
            String str = "-";
            String resultCount = str.repeat(this.count);
            return this.name + " : " + resultCount;
        }
    };
}
