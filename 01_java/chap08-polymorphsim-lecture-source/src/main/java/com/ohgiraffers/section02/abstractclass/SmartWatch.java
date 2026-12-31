package com.ohgiraffers.section02.abstractclass;

public class SmartWatch extends Product {
    @Override
    public void abstMethod() {
        System.out.println("Product의 abstMethod()를 SmartWatc가 오버라이딩 함");
    }
}
