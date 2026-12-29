package com.ohgiraffers.section08.objectarray;

public class Application {
    public static void main(String[] args) {
        //객체 배열 선언 및 할당

        //new Car[5] : heap 영역에 Car 타입 "참조형" 변수 5칸 만들기
        // -> Car 참조형 변수 5개 묶음
        //cars : Car 참조형 변수 5개가 묶인 배열을 참조하는 변수
        Car[] carArray = new Car[5];

        carArray[0] = new Car("페라리", 300);
        carArray[1] = new Car("람보르기니", 350);
        carArray[2] = new Car("롤스로이스", 250);
        carArray[3] = new Car("부가티베이론", 400);
        carArray[4] = new Car("포터", 500);


        //같은 타입의 객체를 묶어 놓은 배열이므로 for문으로 일괄 처리 가능
        for (int i = 0; i < carArray.length; i++) {
            carArray[i].driveMaxSpeed();
        }
        System.out.println();
        System.out.println("===========================================");

        Car[] cars2 = {
                new Car("테슬라", 300),
                new Car("닷지", 300),
                carArray[3] // 얕은 복사

        };

        for(Car car : cars2){
            car.driveMaxSpeed();
        }
    }
}
