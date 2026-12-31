package com.ohgiraffers.section01.object;

public class Application {
    public static void main(String[] args) {
        Book b1 = new Book(1, "홍길동전", "허균", 18000);
        Book b2 = new Book(2, "목민심서", "정약용", 24000);
        Book b3 = new Book(3, "채식주의자", "한강", 32000);

        /*print 구문, 문자열 이어쓰기에 참조형 변수가 사용되면 컴파일러가 .toString()을 추가해줌*/
        System.out.println("b1.toStirng() : " + b1.toString());
        System.out.println("b2: " + b2);
        System.out.println("b3: " + b3 + Math.random());

        /*equals() 오버라이딩 확인*/
        Book b4 = new Book(3, "채식주의자", "한강", 32000);

        //b3, b4 동일 비교(== : 참조하는 주소 비교)
        System.out.println("두 인스턴스의 == 연산 비교(동일?) : " + (b3 == b4)); // false

        //b3, b4 동등 비교(equals() : 객체가 가지고 있는 필드 값이 모두 같은지 비교)
        System.out.println("두 인스턴스의 equals() 비교(동등?) : " + (b3.equals(b4))); //false

        //b3, b4 hashCode() 비교
        System.out.println("b3.hashCode() : " + b3.hashCode());
        System.out.println("b4.hashCode() : " + b4.hashCode());

    }
}
