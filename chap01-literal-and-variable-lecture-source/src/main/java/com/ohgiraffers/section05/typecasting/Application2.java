package com.ohgiraffers.section05.typecasting;

public class Application2 {
    public static void main(String[] args) {
        //강제 형변환

        //정수끼리 강제 형변환
        long lnum1 = 100L;
        int inum1 = (int)lnum1;

        short snum1 = (short)inum1;
        byte bnum1 = (byte)snum1;

        //실수끼리 강제 형변환
        double dnum2 = 0.1234566798987243124525253645636345523413442552;
        System.out.println("dnum2 = " + dnum2);
        System.out.println("dnum2 = " + (float)dnum2); //데이터손실발생
        
        //정수 연산시 데이터 손실
        int inum3 = 317;
        byte bnum3 = (byte)inum3;
        System.out.println("bnum3 = " + bnum3);
        
        //소수점 버림
        double dnum4 = 123.456789;
        System.out.println("dnum4 = " + (int)dnum4);
        
        //숫자 -> 문자
        int inum5 = 99;
        char ch5 = (char)inum5;
        System.out.println("ch5 = " + ch5);

        //문자 -> 숫자
        System.out.println((int)'Z');

        

    }
}
