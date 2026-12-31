package com.ohgiraffers.section02.abstractclass;


/*추상 클래스 : 미완성인 메서드를 0개 이상 갖고 있는 클래스
* - 인스턴스로 생성 불가한 클래스*/

//상품 클래스
public abstract class Product {
    /*필드*/
    // 일반 적인 필드(멤버변수)를 가짐
    private int nonStaticField; //인스터느 변수
    private static int staticField; // 클래스 변수 == 스태틱 변수

    /*메서드*/

    //생성자
    // - 추상 클래스는 직접 인스턴스 생성 불가
    // - 상속 받은 자식 내 부모 부분 생성을 위해 필요함
    public Product(){} // 생성자 생성

    //클래스만의 메서드

    /*추상 클래스는 일반적인 메서드를 가질 수 있다*/
    public void nonStaticMethod(){
        System.out.println("Product 클래스의 nonStaticMethod()");
    }

    public void StaticMethod(){
        System.out.println("Product 클래스의 StaticMethod()");
    }

    // 추상 메서드(abstract method)
    // - 메서드 선언부만 존재( {} 부분 없음 )
    // - abstract 메서드임을 명시하기 위해 abstract 키워드 반드시 붙혀야함 / 클래스에도 마찬가지
    // - 추상 메서드는 상속 받은 자식 클래스에서 무조건 오버라이딩이 되어야함.

    public abstract void abstMethod();
}
