package org.ohgiraffers.section04.scanner;

import javax.lang.model.SourceVersion;
import java.util.Scanner;

public class Application1 {
    public static void main(String[] args) {
        //java.util.Scanner
        //텍스트 입력 클래스

        //Scanner 객체 생성
        //입력 인식 장치 생성
        Scanner sc = new Scanner(System.in);

        //자료형 별 값 입력 받기
        //문자열(단어) 입력 받기
        System.out.print("이름 입력 : ");
        String name = sc.next(); // 입력된 첫 번째 토큰을 읽어와 문자열로 반환
        System.out.println("이름 : " + name);

        //문장 입력 받기
        sc.nextLine();
        System.out.print("주소 입력 : ");
        String address = sc.nextLine(); // 엔터가 입력되기 전까지 모든 토큰을 문자열로 반환
        System.out.println("주소 : " + address);

        //정수 입력 받기
        //정수가 아닌 다른 자료형 또는 int 범위 초과시 에러 발생
        System.out.print("나이 입력 : ");
        int age = sc.nextInt(); // 첫 번째 토큰을 정수로 반환
        System.out.println("나이 : " + age);

        //실수 입력 받기
        System.out.print("키 입력 : ");
        double heigh = sc.nextDouble();
        System.out.println("키 : " + heigh);

        //논리 값 입력 받기
        System.out.print("true / false 입력 : ");
        boolean isTrue = sc.nextBoolean();
        System.out.println("isTrue : " + isTrue);
    }
}
