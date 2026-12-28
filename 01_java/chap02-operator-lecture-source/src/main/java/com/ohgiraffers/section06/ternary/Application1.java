package com.ohgiraffers.section06.ternary;

public class Application1 {
    public static void main(String[] args) {
        //삼항연산자
        // 조건식 ? true : false;
        int num1 = 10;
        int num2 = -10;
        String result1 = (num1 > 0) ? "양수" : "음수";
        String result2 = (num2 > 0) ? "양수" : "음수";
        System.out.println("num1 = " + result1);
        System.out.println("num2 = " + result2);
        System.out.println("");

        char gender1 = '남';
        char gender2 = '여';
        String result3 = (gender1 == '남') ? "남성" : "여성";
        String result4 = (gender2 == '남') ? "남성" : "여성";
        System.out.println("gender1 = " + result3);
        System.out.println("gender1 = " + result4);
        System.out.println("");

        System.out.println("====== 삼항 연산자 중첩 사용 ======");
        //정수의 종류 : 양수, 음수, 0
        int num3 = 1;
        String result5 = (num3 == 0) ? "0임." : (num3 > 0 ? "양수" : "음수");
        System.out.println("result5 = " + result5);
    }
}
