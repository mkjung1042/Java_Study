package com.ohgiraffers.section01.conditional;

import java.util.Scanner;

public class D_switch {
    /*switch(비교할변수) {

		case 비교값1 :
						비교값1과 일치하는 경우 실행할 구문;
						break;
		case 비교값2 :
						비교값2와 일치하는 경우 실행할 구문;
						break;
		default :
						case에 모두 해당하지 않는 경우 실행할 구문;
						break;
}*/

    //식 : 정수 or 문자 or 문자열 결과가 변환되는 변수 또는 연산식
    //break; : switch 구문의 수행을 멈추는 키워드

    //switch 사용법
    public void testSimpleSwitchStatement(){
        Scanner sc = new Scanner(System.in);

        System.out.print("첫 번째 정수 : ");
        int first = sc.nextInt();

        System.out.print("두 번째 정수 : ");
        int second = sc.nextInt();

        System.out.print("연산 기호 입력 : ");
        char op = sc.next().charAt(0);

        int result = 0;

        switch (op){
            case '+' :
                result = first + second;
                break;

            case '-' :
                result = first - second;
                break;

            case 'X' :
            case 'x' :
                System.out.println("x 선택"); // break가 없다면 다음 case로 이동

            case '*' :
                result = first * second;
                break;

            case '/' :
                result = first / second;
                break;

            case '%' :
                result = first % second;
                break;

            default:
                System.out.println("잘못된 연산자 입니다.");
        }
        //System.out.println(first +" "+ op +" "+second+" = "+" "+result);
        System.out.printf("%d %c %d = %d\n",first, op, second, result);
    }

    //java 14버전에 추가된 case 작성 방식
    public void improveSimpleSwitchStatement(){
        Scanner sc = new Scanner(System.in);

        System.out.print("첫 번째 정수 : ");
        int first = sc.nextInt();

        System.out.print("두 번째 정수 : ");
        int second = sc.nextInt();

        System.out.print("연산 기호 입력 : ");
        char op = sc.next().charAt(0);

        int result = switch (op) { // 이건 처음 봄.
            case '+' -> first + second;
            case '-' -> first - second;
            case 'X','x','*' -> first * second;
            case '/' -> first / second;
            case '%' -> first % second;
            default -> {
                System.out.println("잘못된 연산자 입니다.");
                yield 0;
            }
        };

        //System.out.println(first +" "+ op +" "+second+" = "+" "+result);
        System.out.printf("%d %c %d = %d\n",first, op, second, result);
    }
}
