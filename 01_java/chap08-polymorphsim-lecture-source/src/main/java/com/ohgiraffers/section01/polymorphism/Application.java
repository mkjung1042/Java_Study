package com.ohgiraffers.section01.polymorphism;

import java.util.Random;

public class Application {
    public static void main(String[] args) {
        /*다형성 : 하나의 인스턴스가 여러가지 타입을 가질 수 있는 것
        *
        * Tiger : Tiger이면서, Animal이기도 함
        * Goat : Goat이면서, Animal이기도 함
        * Rabbit : Rabbit이면서, Animal이기도 함
        * */

        // 자식 타입 참조 변수 = 자식 인스턴스 (문제 없음)
        Tiger tiger1 = new Tiger();

        // 부모 타입 참조 변수 = 자식 인스턴스 (문제 없음)
        // - 부모 = 자식 <- 값 처리 원칙에 위배
        // - "자식 인스턴스" 내부에 "부모 인스턴스" 가 존재
        // - 참조 변수가 "부모 인스턴스" 만 참조함
        Animal animal0 = new Animal();
        Animal animal1 = new Tiger();
        Animal animal2 = new Goat();
        Animal animal3 = new Rabbit();

        //Tiger tiger2 = new Animal(); 자식 타입 참조변수 = 부모 인스턴스 X

        animal0.move();
        tiger1.move(); // 오버라이딩한 자식 메서드 실행
        animal1.move();

        //[정적 (프로그램 실행 전 == 컴파일 단계) 바인딩]
        // - 메서드 호출부가 참조 변수의 타입에 맞춰서 연결됨
        // 프로그램 실행 전 animal1.move() -> Animal 클래스의 move()

        //[동적 바인딩]
        // - 실제 인스턴스의 타입에 맞춰서 메서드가 연결 됨
        // 프로그램 실행 중 animal1.move 하게 되면 Tiger의 오버라이딩한 move() 실행 됨

        animal2.move(); // 컴파일 단계 : Animal, 런타임 : Goat
        animal3.move(); // 컴파일 단계 : Animal, 런타임 : Rabbit

        System.out.println("========= 업 캐스팅 / 다운 캐스팅 =========");
        /*업 캐스팅 : 자식 -> 부모
        *  - 부모참조변수 = 자식인스턴스
        *  ex) Animal animal1 = new Tiger();
        *
        * 다운 캐스팅 : 부모 -> 자식
        *  - (자식자료형)부모참수변수 = 자식인스턴스
        *  - == 자식참조변수 = 자식인스턴스
        * */

        //animal1,2,3는 업케스팅 상태임
        // -> 참조 변수가 부모타입(Animal) 타입임
        //    참조하는 "자식" 인스턴스 중 "부모" 부분만 볼 수있음
        // 특징 : animal1,2,3는 Animal의 멤버만 참조 가능
        //animal1.bite(); 업캐스팅 -> 자식 멤버 호출 불가

        //다운 캐스팅 1 : 강제 형변환
        //(Tiger)animal1.bite(); // 연산자 우선순위중 "." 먼저되서 오류
        ((Tiger)animal1).bite(); //()로 묶어 우선순위 바꾸기
        ((Goat)animal2).heading();
        ((Rabbit)animal3).jump();

        //다운 캐스팅 2 : 얕은 복사
        //Animal animal1 = new Tiger();
        Tiger t1 = (Tiger)animal1;
        t1.bite();

        /*다운 캐스팅 시 문제점*/
        Animal animal4 = new Goat(); // 업캐스팅

        // 잘못된 다운캐스팅을  시도 -> 컴파일 오류 발생하지 않음
        // ((Tiger)animal4).bite(); //java.lang.ClassCastException
        // Goat는 Tiger로 형변환 할 수없음
        // 부모 - 자식 관계만 형변환 가능

        System.out.println("========== 다운 캐스팅 문제점 해결 ============");
        /* 참조형변수(a) instance 클래스명(b)
        *  - a가 참조하고 있는 인스턴스가 b 타입이 맞는지 확인
        *  == a가 참조하고 있는 인스턴스가 b 타입을 상속하고 있는지 확인
        *  == a가 참조하고 있는 인스턴스가 b 타입이 있는지 확인
        *  - 맞으면 true, 아니면 false
        *  -> a를 b로 업/다운 캐스팅 할 수 있음*/
        //Animal animal4 = new Goat();
        System.out.println(animal4 instanceof Goat);
        System.out.println(animal4 instanceof Animal);

        Animal animal5 = new Rabbit();
        if(animal5 instanceof Tiger){ // animal5 가 참조하는 인스턴스가 Tiger이 맞다면? == false
            ((Tiger)animal5).bite();
        }

        else if (animal5 instanceof Goat) { //animal5 가 참조하는 인스턴스가 Goat 맞다면? == false
            ((Goat)animal5).heading();
        }

        else if (animal5 instanceof Rabbit) {
            ((Rabbit)animal5).jump();
        }

        else{
            System.out.println("그냥 Animal 입니다");
        }

    }
}
