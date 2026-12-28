package com.ohgiraffers.level01.basic;

import java.util.Scanner;

public class Application01 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[5];

        System.out.print("정수 5개를 입력하세요: ");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.print("저장된 값: ");

        for (int num : numbers) {
            System.out.print(num + " ");
        }

        System.out.println();

        sc.close();
    }
}
