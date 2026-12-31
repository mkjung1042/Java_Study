package com.ohgiraffers.section04.wrapper;

public class Application1 {
    public static void main(String[] args) {
        /*Wrraper Class 사용법 이해하기*/
        int num = 128;

        // 기본 자료형 변수는 객체가 아님 / .연산자로 참조할 것이 없음
        //System.out.println(num.);

        /* Boxing : int -> Integer*/
        
        //Integer iNum = new Integer(num);
        
        Integer iNum = Integer.valueOf(num); // 수동 포장
        System.out.println(iNum.intValue()); // 저장된 값을 int로 반환
        
        /*Auto Boxing 컴파일러가 자동 포장*/
        Integer iNum2 = 300; // int -> Integer로 변환
        System.out.println("iNum2 = " + iNum2);
        
        /* Unoxing : Integer -> int */
        int num3 = iNum2.intValue();
        
        /*Auto Unboxing*/
        int num4 = iNum2;
        System.out.println("num4 = " + num4);

        //int == Integer -> int == int
        System.out.println(num == iNum);
    }
}
