package com.ohgiraffers.section03.intrfaceimplements;

public class Application2 {
    public static void main(String[] args) {
        //Calculator calculator = new Calculator(); /*인터페이스는 인스턴스 생성 불가*/

        //Calculator calculator = new JMKCalculator();
        Calculator calculator = new JHSCalculator();
        System.out.println("plus     : " + calculator.plus(100, 70));
        System.out.println("minus    : " + calculator.minus(20, 200));
        System.out.println("multiple : " + calculator.multiple(23, 7));
        System.out.println("divide   : " + calculator.divide(5, 0));
        System.out.println("mod      : " + calculator.mod(10, 3));
    }
}
