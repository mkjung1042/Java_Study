package com.ohgiraffers.section01.extend;

import java.util.Random;

public class Application {
    public static void main(String[] args) {
        Car car = new Car();
        car.soundHorn();
        car.run();
        car.soundHorn();
        car.stop();
        System.out.println();

        System.out.println("===================================");
        FireCar fireCar = new FireCar(); //소방차
        fireCar.soundHorn();
        fireCar.run();
        fireCar.soundHorn();
        fireCar.stop();
        System.out.println();

        System.out.println("===================================");
        Racingcar racingcar = new Racingcar(); //레이싱카
        racingcar.soundHorn();
        racingcar.run();
        racingcar.soundHorn();
        racingcar.stop();
        System.out.println();

        System.out.println("===================================");
        F1Car f1Car = new F1Car();
    }
}
