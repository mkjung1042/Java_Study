package org.ohgiraffers.section03.math;

import java.util.Random;

public class Application2 {
    public static void main(String[] args) {
        //사용자 지정 범위 난수 발생
        // Math.random()

        // 0 ~ 12
        int random1 = ((int)(Math.random() * 13));
        System.out.println("0 ~ 12 사이 난수 발생 : " + random1);
        System.out.println("");

        // 1 ~ 10
        int random2 = ((int)(Math.random() * 10)+1);
        System.out.println("1 ~ 10 사이 난수 발생 : " + random2);
        System.out.println("");

        //lotto 1 ~ 45
        int random3 = ((int)(Math.random() * 45)+1);
        System.out.println("lotto 1 ~ 45 : " + random3);
        System.out.println("");

        //Random 클래스
        // 0 ~ 9 난수 발생
        Random random = new Random();
        int random4 = random.nextInt(10);
        System.out.println("0 ~ 9 난수발생 :  " + random4);
        System.out.println("");

        // 1 ~ 45 난수 발생
        int random5 = random.nextInt(45) + 1;
        System.out.println("1 ~ 45 난수 발생 :" + random5);
        System.out.println("");

    }
}
