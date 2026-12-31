package com.ohgiraffers.section03.intrfaceimplements;

public class Application {
    public static void main(String[] args) {
        /*인터페이스는 인스턴스 생성 불가*/
        //InterProduct interProduct = new InterProduct();

        /*인터페이스는 부모 타입 참조 변수가 될 수 있다. (업캐스팅)*/
        InterProduct interProduct = new Product();

        /*오버라이딩된 메서드 호출*/
        interProduct.nonStaticMethod(); // 부모의 미완성메서드 -> 자식의 오버라이딩된 메서드 실행
        interProduct.abstMethod(); // 부모의 미완성메서드 -> 자식의 오버라이딩된 메서드 실행
        interProduct.defaultMethod(); // 부모꺼 그래도 출력

        /*상수형 필드 확인 (인터페이스명.필드명)*/
        System.out.println(InterProduct.MAX_NUM);
        System.out.println(InterProduct.MIN_NUM);

        /*static 메서드 호출 확인(인터페이스명.메서드명())*/
        InterProduct.staticMethod();
    }
}
