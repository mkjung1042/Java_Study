package com.ohgiraffers.section01.extend;

public class FireCar extends Car{ // Car클래스 상속 받음
    //기본생성자
    public FireCar(){
        /*super() 생성자
        *  - 자식 객체 생성 시 부모 객체를 생성하기 위해서
        *    부모의 생성자를 호출하는 메서드
        *    미작성 시 컴파일러가 자동으로 추가
        *    부모가 먼저 생성되야하기 때문에 무조건 첫째줄에 작성해야함
        *    자식 객체가 생성될 때 부모 객체가 있어야 하므로
        *    부모 생성자를 호출해야함, 부모 이름 직접 쓰는게 아니라 super라고 쓴다.*/
        super();
        System.out.println("FireCar 기본생성자 호출됨");
    }

    //FireCar만의 기능
    public void spraywater(){
        System.out.println("물 뿌리기");
    }

    /*오버라이딩
    *  - 부모로 부터 상속 받은 메서드를 자식이 재정의 하는 것(덮어쓰기)
    *  - 성립 조건
    *    1) 메서드명, 매개 변수, 반환형 모두 동일
    *    2) 접근 제어자는 같거나 넓은 범위여야함
    * */

    /*@Override 어노테이션
    * 역할
    *  - 1. 개발자가 메서드 오버라이딩 여부 확인
    *  - 2. 컴파일러에게 오버라이딩 성립 조건이 맞는지 확인하라는 명령*/
    @Override
    public void soundHorn(){ // 부모와 이름·리턴타입·매개변수 똑같이
        System.out.println("삐뽀삐뽀"); // 내용만 소방차에 맞게 교체
    }



}
