package com.ohgiraffers.section01.extend;

public class Racingcar extends Car{ // Car클래스 상속 받음
    //기본생성자
    public Racingcar(){
        super();
        System.out.println("RacingCar 기본 생성자 호출됨");
    }

    @Override
    public void stop() {
        System.out.println("레이싱카가 속도를 점점 줄인다");
        /*super 참조변수
        *  - 자식이 상속 받은 부모 부분을 참조하는 변수*/
        super.stop(); // 부모의 stop()을 호출함(오버라이딩 전 stop()을 호출하는거임)
    }

    //Racingcar만의 기능
    public void useBooster(){
        System.out.println("부스터 ~~!");
    }
}
