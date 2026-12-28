package com.ohgiraffers.level03.hard;

import java.util.Scanner;
import java.util.Arrays;

public class Application1 {
    public static void main(String[] args) {
        /* Q1. 정수형 배열에 저장된 값들을 순차 정렬(오름차순)하여 출력하세요.
         *
         * -- 입력 예시 --
         * 정수 5개를 입력하세요: 5 2 3 1 4
         *
         * -- 출력 예시 --
         * 정렬된 값: 1 2 3 4 5
         * */
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.print("정수 5개를 입력하세요 : ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        /*for (int i = 0; i < arr.length; i++) { //sort 메서드 이용
            Arrays.sort(arr);
        }*/
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {      // 앞이 더 크면 바꿈
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }



        System.out.print("정렬된 값: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
