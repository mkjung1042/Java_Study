package com.ohgiraffers.section03.intrfaceimplements;

/*부모 클래스 -상속(extends)- 자식 클래스
* 부모 인터페이스 -상속(implements)- 자식 클래스
* 부모 인터페이스 -상속(extends)- 자식 인터페이스  / 인터페이스가 부모 자식이 합쳐저서 확장되는 느낌
* 부모 클래스 -상속 불가- 자식 인터페이스 / 자식은 미완성된 메서드만 갖고 있어야하는데 부모쪽에서 미완성이 아닌거는 상속을 못받음
*
*  - 클래스는 단일 상속만 가능
*  - 인터페이스는 다중 상속 가능*/

public class Product implements InterProduct, java.io.Serializable{ //java.io.Serializable
    @Override
    public void nonStaticMethod() {
        System.out.println("Product가 구현한 nonStaticMethod()");
    }

    @Override
    public void abstMethod() {
        System.out.println("Product가 구현한 abstMethod()");
    }
}
