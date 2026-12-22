package com.ohgiraffers.section05.typecasting;

public class Application1 {
    public static void main(String[] args) {
        /* 자동형변환
        * 컴파일러가 자동으로 수행해주는 타입 변환 작은 자료형 --> 큰 자료형*/
        
        int inum1 = 10;
        long lnum = inum1; // 10 -> 10L
        System.out.println("lnum = " + lnum);
        
        int inum2= 20;
        long lnum2 = 100L;
        long result2 = inum2 + lnum2;
                       // 20L + 100L
        System.out.println("result2 = " + result2);

        int inum3 = 100;
        float fnum3 = 1.5F;
        float result3 = inum3 + fnum3;
                        //100.0f + 1.5f
        System.out.println("result3 = " + result3);

        // long -> float
        long lnum4 = 200L;
        float fnum4 = lnum4;

        // char -> int
        char ch5 = '가';
        int inum5 = ch5;
        System.out.println("inum5 = " + inum5);

        //boolean 논리형 숫자타입의 형변환 규칙에서 제외

        
        
    }
}
