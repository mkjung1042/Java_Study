package com.ohgiraffers.level03.hard;

import java.util.Scanner;

public class Application2 {
    public static void main(String[] args) {
        /* Q2. 3x3 크기의 정수형 가변 배열을 선언하고 값을 입력받아 저장한 후, 각 행의 합계를 출력하세요.
         *
         * -- 입력 예시 --
         * 배열 값을 입력하세요:
         * 1 2
         * 3 4 5
         * 6
         *
         * -- 출력 예시 --
         * 행 1의 합: 3
         * 행 2의 합: 12
         * 행 3의 합: 6
         * */
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][];
        arr[0] = new int[2];
        arr[1] = new int[3];
        arr[2] = new int[1];

        System.out.println("배열 값을 입력하세요 : ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];
            }
            System.out.println("행 " + (i + 1) + "의 합: " + sum);
        }




    }
}
