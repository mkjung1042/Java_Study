package com.ohgiraffers.section02.abstractclass;

public class SmartPhone extends Product{
    @Override // 부모의 추상메서드를 오버라이딩이 강제됨 / 안하게되면 오류남
    public void abstMethod() {
        System.out.println("Product의 추상메서드(abstMathod()) SmartPhone이 오버라이딩 함");

    }
}
