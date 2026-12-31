package com.ohgiraffers.section03.intrfaceimplements;
/*인터페이스*/
public interface InterProduct {

    // 상수형 필드만 가질 수 있다.(public static final을 작성하지 않아도 자동으로 붙음)
    public static final int MAX_NUM = 100;
    int MIN_NUM = 0;

    //public InterProduct(){} 생성자는 가질 수 없음 / 추상메서드, 상수형 필드만 가질 수 있기 때문에

    // 추상메서드 (자동으로 public abstract)
    public abstract void nonStaticMethod();
    void abstMethod();

    /*jdk 1.8(java 8 version)에서 추가된 기능
    * 1. static 메서드 선언 및 정의 가능*/
    public static void staticMethod(){
        System.out.println("InterProduct에 정의된 staticMethod()");
    }

    /*2. default 메서드 선언 및 정의 가능
    *  - default 키워드 명시
    *  - non-static 메서드만 가능
    *  - 오버라이딩이 강제되지 않음
    * */
    public default void defaultMethod(){
        System.out.println("InterProduct에 정의된 defaultMathod()");
    }

}
