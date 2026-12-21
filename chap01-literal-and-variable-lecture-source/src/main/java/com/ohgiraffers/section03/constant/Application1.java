package com.ohgiraffers.section03.constant;

public class Application1 {
    public static void main(String[] args) {
        /*변수에 한 번 대입된 값이  변하지 않는 변수*/

        // 상수 선언
        final int AGE;
        AGE = 24; //상수 선언 후 초기화 가능
        //AGE = 17; 에러

        /*상수 명명 규칙*/
        // - 대문자 + snake-case
        final int max = 100;
        final int MAX_SCORE = 100;

        /*상수 사용 방법 == 변수 사용 방법*/
        System.out.println("MAX_SCORE = " + MAX_SCORE);
        System.out.println(Math.PI);

    }
}
