package com.ohgiraffers.section02.finalkeyword;

public class SubClass extends SuperClass{ // SuperClass 상속 받음

    //methodA 는 final메서드가 아니여서 오버라이딩 가능
    @Override
    public void methodA() {
        super.methodA();
    }

    /*
    final 메서드기 때문에 불가능
    * @Override
    public void methodB() {
        super.methodB();
    }*/
}
