package org.ohgiraffers.section04.scanner;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Application2 {
    public static void main(String[] args) {
        //Scanner 사용시 유의 사항
        // 1. 개행 문자를 남기는 메서드 뒤에 nextLine()이 오면 입력을 넘어감

        Scanner sc = new Scanner(System.in);
        System.out.print("정수 입력 : ");
        int num = sc.nextInt();
        sc.nextLine(); // 입력 버퍼에 남은 \n 을 미리 빼서 제거
        System.out.println("num = " + num);

        System.out.print("문자열 입력 : ");
        String str = sc.nextLine();
        System.out.println("str = " + str);

        // 2.
        System.out.print("문자(단어) 입력 : ");
        String word = sc.nextLine();
        System.out.println("word = " + word);

        System.out.print("숫자 입력 : ");
        int num2 = sc.nextInt();
        sc.nextLine();
        System.out.println("num1 = " + num2);

        // 3. Scanner는 문자1개(char) 입력 지원 안함.
        System.out.print("문자 1개 입력 : ");
        //char ch = sc.nextChar(); 존재하지 않음
        char ch = sc.nextLine().charAt(0); // char String.charAt(인덱스번호)  /  문자열에서 지정된 문자 1개를 char형태로 변환
        System.out.println("ch = " + ch);


    }
}
