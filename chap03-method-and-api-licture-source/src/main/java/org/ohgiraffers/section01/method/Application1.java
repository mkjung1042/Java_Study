package org.ohgiraffers.section01.method;

public class Application1 {
    public static void main(String[] args) {
        // method 기능 , 동작
        // main() method java 프로그램 실행 시 제일 먼저 호출되는 메서드 JDK -> JRE -> JVM
        // 호출 시 {} 안에 지정된 동작 수행

        System.out.println("main() 메서드 호출");

        // 별도 선언 메서드 호출
        Application1 application1 = new Application1();
        application1.methodA();
        application1.methodB();
        application1.methodC();

        System.out.println("main() 메서드 종료");
    }// main() end

    //메서드 선언 : 접근제어자 반환형 메서드명(매개변수){}
    //메서드 정의 : {} 내에 원하는 동작을 코드로 작성
    public void methodA() {
        System.out.println("methodA 호출");
        System.out.println("methodA 종료");
    }

    public void methodB() {
        System.out.println("methodB 호출");
        System.out.println("methodB 종료");
    }

    public void methodC() {
        System.out.println("methodC 호출");
        System.out.println("methodC 종료");
    }
}
