package com.ohgiraffers.section03.intrfaceimplements;

public interface Calculator {
    //public static final자동으로 붙음
    double PI = 3.14;
    int MAX_NUM = 100;
    int MIN_NUM = -100;

    // public abstract 붙음
    int plus(int num1, int num2);

    int minus(int num1, int num2);

    int multiple(int num1, int num2);

    double divide(int num1, int num2);

    int mod(int num1, int num2);
}
