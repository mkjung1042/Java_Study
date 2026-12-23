package com.ohgiraffers.section01.conditional;
import java.util.Scanner;

public class A_if {

    /*
    [ if 문 ]
    if (조건식) {
        조건식이 true인 경우 수행할 코드;
    }
     */

    /** if 단독 사용 흐름 확인 **/
    public void testSimpleIfStatement() {

        Scanner sc = new Scanner(System.in);

        System.out.print("정수 하나 입력 : ");
        int input = sc.nextInt();

        if (input % 2 == 0) {
            System.out.println("입력한 정수 : 짝수");
        }

        System.out.println("프로그램 종료");

    }

    //중첩 if문
    public void testNestedIfStatement(){

        Scanner sc = new Scanner(System.in);
        System.out.println("정수 하나 입력 : ");
        int input = sc.nextInt();

        if(input > 0){
            if(input % 0 == 1){
                System.out.println("홀수");
            }
        }


    }

}