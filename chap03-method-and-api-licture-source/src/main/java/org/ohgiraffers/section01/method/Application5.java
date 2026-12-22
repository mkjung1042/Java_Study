package org.ohgiraffers.section01.method;

public class Application5 {
    public static void main(String[] args) {
        //static 고정된

        //non static 메서드 호출
        Application5 application5 = new Application5();
        System.out.println(application5.plus(1, 2));

        //static 메서드 호출
        // 동일한 클래스 내에 작성된 static 메서드는 클래스명 생략 가능하다.
        System.out.println(minus(1,2));
    }

    public String plus(int num1, int num2){ //non-static
        return "합계 : " + (num1 + num2);
    }

    public static String minus(int num1, int num2){ //static 메서드
        return "차 : " + (num1 - num2);
    }
}
