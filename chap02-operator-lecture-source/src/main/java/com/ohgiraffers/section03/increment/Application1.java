package com.ohgiraffers.section03.increment;

public class Application1 {
    public static void main(String[] args) {
        //증감연산자
        // - 단항연산자임 1증가 or 1감소
        // - 전위 / 후위
        // - 전위 : 모든 연산중 제일 먼저 연산수행
        // - 후위 : 모든 연산중 제일 늦게 연산수행

        int num = 20;
        System.out.println("num = " + num); //20
        num++; //후의
        System.out.println("num++ = " + num); //21
        num--;
        System.out.println("num-- = " + num); //20
        ++num; //전위
        System.out.println("++num = " + num); //21
        --num;
        System.out.println("--num = " + num); //20
        
        //전위
        int num2 = 10;
        int num3 = ++num2 + 5;
        System.out.println("num2 = " + num2); //11
        System.out.println("num3 = " + num3); //16

        int num4 =50;
        int num5 = num4-- +10;
        System.out.println("num4 = " + num4);
        System.out.println("num4 = " + num5);

        int a = 3;
        int b = ++a + 5;    // a = 4  b = 9
        int c = b-- + a +1; // a = 4  b = 9 c = 14
        int result = (a++) + (b--) - (--c); // a = 4  b = 8 c = 13
        //           (4++) + (8--) - (--14) = -1

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("result = " + result);

        
    }
}
