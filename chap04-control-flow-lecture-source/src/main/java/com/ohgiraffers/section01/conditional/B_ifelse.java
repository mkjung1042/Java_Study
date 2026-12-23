package com.ohgiraffers.section01.conditional;

import java.util.Scanner;

public class B_ifelse {

    /** if - else 문 */
    public void testSimpleIfElseStatement() {

        Scanner sc = new Scanner(System.in);

        System.out.print("정수 하나 입력 : ");
        int input = sc.nextInt();

        if (input % 2 == 0) {
            System.out.println("입력한 정수 : 짝수");
        } else {
            System.out.println("입력한 정수 : 홀수");
        }

    }

    public void testNestedIfElseStatement() {

        Scanner sc = new Scanner(System.in);

        System.out.print("정수 하나 입력 : ");
        int input = sc.nextInt();

        if (input % 2 == 0) {
            if (input == 0) {
                System.out.println("입력한 정수 : 0");
            } else {
                System.out.println("입력한 정수 : 짝수");
            }
        } else {
            System.out.println("입력한 정수 : 홀수");
        }

    }

}

