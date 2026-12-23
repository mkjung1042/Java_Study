package com.ohgiraffers.section01.conditional;

import java.util.Scanner;

class C_ifElseif {

    /* if - elseif - else 문*/
    public void testIfElseIfStatement() {

        Scanner sc = new Scanner(System.in);

        System.out.print("이름 : ");
        String name = sc.nextLine();

        System.out.print("성적 : ");
        int score = sc.nextInt();

        String grade = "";              // 비어있는 문자열 선언. 나중에 값을 넣을 예정

        if (score >= 90) {
            grade = "A";
        } else if (score >= 80) {
            grade = "B";
        } else if (score >= 70) {
            grade = "C";
        } else if (score >= 60) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("name : " + name);
        System.out.println("score : " + score + "점");
        System.out.println("grade : " + grade);

    }


    /* 중첩 if 문 */
    public void testNestedIfElseIfStatement() {

        Scanner sc = new Scanner(System.in);

        System.out.print("이름 : ");
        String name = sc.nextLine();

        System.out.print("성적 : ");
        int score = sc.nextInt();

        String grade = "";

        if (score >= 90) {
            grade = "A";
            if (score >= 95) grade += "+";
        } else if (score >= 80) {
            grade = "B";
            if (score >= 85) grade += "+";
        } else if (score >= 70) {
            grade = "C";
            if (score >= 75) grade += "+";
        } else if (score >= 60) {
            grade = "D";
            if (score >= 65) grade += "+";
        } else grade = "F";

    }

}
