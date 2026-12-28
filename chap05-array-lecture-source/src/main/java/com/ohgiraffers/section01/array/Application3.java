package com.ohgiraffers.section01.array;

public class Application3 {
    public static void main(String[] args) {
        /*java 불변의 법칙
        * 1. 지역변수(stack)는  초기화 되어야지만 사용 할 수 있다
        * 2. heap 영역에 할당된 공간은 빈 칸으로 있을 수 없다.*/


        //초기화가 안됨상태
        //int[] iarr;
        //System.out.println("iarr = " + iarr);

        //배열 선언 및 할당 + 초기화
        int[] iarr = new int[10];
        for (int i = 0; i < iarr.length; i++) {
            iarr[i] = (int)(Math.random() * 100);
        }

        for(int i : iarr){
            System.out.println("iarr[i] = " + i);
        }

        //배열 선언과 동시에 초기화
        double[] darr = {1.0, 2.2, 3.14, 4.5, 5.555};

        double[] darr2;
        //darr2 = = {1.0, 2.2, 3.14, 4.5, 5.555}; // 할당 + 초기화 == 에러
        darr2 = new double[]{1.0, 2.2, 3.14, 4.5, 5.555}; // 할당 + 초기화

        for (double i : darr){
            System.out.println("darr[i] = " + i);
        }
    }
}
