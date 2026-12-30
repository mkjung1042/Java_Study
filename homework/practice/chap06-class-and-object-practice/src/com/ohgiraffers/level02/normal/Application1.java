package com.ohgiraffers.level02.normal;

public class Application1 {
    public static void main(String[] args) {
        Calculator c = new Calculator();

        System.out.println("3 + 5 = " +c.add(3,5));
        System.out.println("1 + 2 + 3 = "+c.add(1,2,3));

    }
}
