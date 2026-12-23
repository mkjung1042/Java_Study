package com.ohgiraffers.level02.normal;

public class Application01 {
    public static void main(String[] args) {
        RandomMaker maker = new RandomMaker();
        System.out.println("1 ~ 100 난수 : " + maker.generate());
        System.out.println("50 ~ 60 난수 : " + maker.generateInRange(50, 60));
    }

}
