package racingcar.model;

import lombok.Getter;


// 자동차의 필드를 정의하고 메서드로 필드를 조정하는 책임
// 1. 필드 (이름, 이동카운트)
// 2. Car 객체 생성 (객체 생성 시 발리데이션 진행, count는 초기화)
// 3. going : 결과값에 따라 움직임

@Getter
public class Car {
    private final String name;
    private int count;

    public Car(String name){
        if(this.validationName(name)){
            throw new IllegalArgumentException("자동차 이름은 5글자 이하만 가능합니다.");
        }
        this.name = name;
        this.count = 0;
    }

    // 전진하는 메서드
    public void going (boolean isGo){
        if(!isGo) return;
        count++;

    }

    // name 발리데이션
    private boolean validationName(String name){
        return name.length() > 5;
    }

}
