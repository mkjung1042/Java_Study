package com.ohgiraffers.section02.looping;

import com.ohgiraffers.section01.conditional.B_ifelse;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Application1 {
    public static void main(String[] args) {
        A_for a_for = new A_for();

       /* a_for.testSimpleForStatement();

        a_for.testForExample1();

        a_for.testForExample2();

        a_for.testForExample3();

        a_for.testForExample4();

        a_for.testForExample5();
        */

        B_nestedFor b_nestedFor = new B_nestedFor();
        /*b_nestedFor.printTable();

        b_nestedFor.printtable2();

        b_nestedFor.printGuguDan();

        b_nestedFor.printStar();

        b_nestedFor.printStar2();*/

        C_while c_while = new C_while();
        /*c_while.testSimpleWhileStatement();
        c_while.testWhileExample1();
        c_while.testWDoWhileExample1();*/

        Scanner sc = new Scanner(System.in);
        int input = 0;
        do{
            System.out.println("===== while 에시 선택 메뉴 =====");
            System.out.println("1. testSimpleWhileStatement()");
            System.out.println("2. testWhileExample1()");
            System.out.println("3. testWDoWhileExample1()");
            System.out.println("0. 종료");

            System.out.print("번호 입력 >> ");
            input = sc.nextInt();

            switch (input) {
                case 1 : c_while.testSimpleWhileStatement();
                    break;

                case 2 : c_while.testWhileExample1();
                    break;

                case 3 : c_while.testWDoWhileExample1();
                    break;

                default:
                    System.out.println("메뉴에 없는 번호입니다.");
            }

        }while (input != 0);
            System.out.println("0번을 선택 했습니다. 프로그램을 종료합니다.");


    }
}
