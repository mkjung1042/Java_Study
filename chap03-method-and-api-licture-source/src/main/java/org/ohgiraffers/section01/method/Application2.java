package org.ohgiraffers.section01.method;

public class Application2 {
    public static void main(String[] args) {
        Application2 aplication2 = new Application2();
        System.out.println("main() 호출");
        aplication2.methodA();
        System.out.println("main() 종료");
    }
    public void methodA() {
        System.out.println("methodA 호출");
        methodB();
        System.out.println("methodA 종료");
    }

    public void methodB() {
        System.out.println("methodB 호출");
        methodC();
        System.out.println("methodB 종료");
    }

    public void methodC() {
        System.out.println("methodC 호출");
        methodA();
        System.out.println("methodC 종료");
    }
}
