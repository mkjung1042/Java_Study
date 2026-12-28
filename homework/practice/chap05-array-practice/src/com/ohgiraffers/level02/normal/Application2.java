package com.ohgiraffers.level02.normal;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Application2 {
    public static void main(String[] args) {
        /* Q2. 2개의 정수형 배열을 선언하고, 얕은 복사를 수행한 후 배열의 내용을 출력하세요.
         *
         * -- 입력 예시 --
         * 첫 번째 배열 값을 입력하세요: 1 2 3
         * 두 번째 배열 값 (복사 후): 1 2 3
         * */
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 배열 값을 입력하세요 :");
        int[] arr1 = new int[3];
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = sc.nextInt();
        }

        int[] arr2 = arr1;
        System.out.println("두 번째 배열 값 (복사 후) : " + Arrays.toString(arr2));
    }
}
