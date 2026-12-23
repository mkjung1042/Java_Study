package com.ohgiraffers.level03.hard;
import java.util.Scanner;
public class Application01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 정수 : ");
        int num1 = sc.nextInt();

        System.out.print("두 번째 정수 : ");
        int num2 = sc.nextInt();
        sc.nextLine();
        System.out.print("연산 기호(+, -, *, /) :");
        char op = sc.nextLine().charAt(0);


        int result = 0;
        if (op == '+'){
            result = num1 + num2;
        }
        else if (op == '-'){
            result = num1 - num2;
        }

        else if (op == '*'){
            result = num1 * num2;
        }
        else if (op == '/'){
            if (num2 == 0){
                System.out.println("0 으로 나눌 수 없습니다.");
            }
            else
                result = num1 / num2;
        }

        else {

            System.out.println("지원하지 않는 연산입니다.");

        }

        System.out.println(num1 + " " + op + " " + num2 + " = " + result);
    }
}

