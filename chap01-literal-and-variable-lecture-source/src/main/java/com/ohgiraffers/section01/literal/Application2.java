package com.ohgiraffers.section01.literal;

public class Application2 {
    public static void main(String[] args){
        /*컴퓨처의 값 처리 원칙
         * -같은 형식끼리만 연산 가능
         * -같은 형식 연산의 결과는 꼭 같은 타입이 된다*/
        
        //연산
        //a. 정수와 정수의 연산
        System.out.println("===정수와 정수의 연산===");
        System.out.println(123 + 456);
        System.out.println(123 - 23);
        System.out.println(123 * 10);
        System.out.println(123 / 10);
        System.out.println(123 % 10); //modulo, 줄여서 mod
        System.out.println("");

        //b. 실수와 실수의 연산
        System.out.println("===실수와 실수의 연산===");
        System.out.println(1.23 + 1.23);
        System.out.println(1.23 - 0.23);
        System.out.println(1.23 * 10.0);
        System.out.println(1.23 / 10.0);
        System.out.println(1.23 % 1.0);			//약간의 오차가 생긴다 / 실수(float, double)는 근사치
        System.out.println("");
        
        //c. 정수와 실수의 연산
        System.out.println("===정수와 실수의 연산===");
        System.out.println(123 + 0.5);
        System.out.println(123 - 0.5);
        System.out.println(123 * 0.5);
        System.out.println(123 / 0.5);
        System.out.println(123 % 0.5);
        System.out.println("");

        //d. 문자와 문자의 연산
        System.out.println("===문자와 문자의 연산===");
        System.out.println('a' + 'b');
        System.out.println('a' - 'b');
        System.out.println('a' * 'b');
        System.out.println('a' / 'b');
        System.out.println('a' % 'b');
        System.out.println("");

        //e. 문자와 정수의 연산
        System.out.println("===문자와 정수의 연산===");
        System.out.println('a' + 1);
        System.out.println('a' - 1);
        System.out.println('a' * 2);
        System.out.println('a' / 2);
        System.out.println('a' % 2);
        System.out.println("");

        //f. 문자와 실수의 연산
        System.out.println("===문자와 실수의 연산===");
        System.out.println('a' + 1.0);
        System.out.println('a' - 1.0);
        System.out.println('a' * 2.0);
        System.out.println('a' / 2.0);
        System.out.println('a' % 2.0);
        System.out.println("");

        //g. 문자열과 문자열의 연산
        System.out.println("===문자열와 문자열의 연산==="); // + 연산만 가능
        System.out.println("hello" + "world");
        System.out.println("");
        //System.out.println("hello" - "world");			//에러 발생
        //System.out.println("hello" * "world");			//에러 발생
        //System.out.println("hello" / "world");			//에러 발생
        //System.out.println("hello" % "world");			//에러 발생

        //h. 문자열과 다른 리터럴의 연산 / + 연산에 문자열 포함시 최종결과는 무조건 문자열이됨
        System.out.println("===문자열와 다른 리터럴의 연산===");
        System.out.println("helloworld" + 123);
        System.out.println("helloworld" + 123.456);
        System.out.println("helloworld" + 'a');
        System.out.println("helloworld" + true);
        System.out.println("123" + "456");
        System.out.println("");


        /*
        1. **논리와 논리의 연산**


        //System.out.println(true + false);				//에러 발생
        //System.out.println(true - false);				//에러 발생
        //System.out.println(true * false);				//에러 발생
        //System.out.println(true / false);				//에러 발생
        //System.out.println(true % false);				//에러 발생


        2. **논리와 정수의 연산**


        //System.out.println(true + 1);				    //에러 발생
        //System.out.println(true - 1);				    //에러 발생
        //System.out.println(true * 1);				    //에러 발생
        //System.out.println(true / 2);				    //에러 발생
        //System.out.println(true % 2);				    //에러 발생


        3. **논리와 실수의 연산**


        //System.out.println(true + 1.0);				//에러 발생
        //System.out.println(true - 1.0);				//에러 발생
        //System.out.println(true * 1.0);				//에러 발생
        //System.out.println(true / 2.0);				//에러 발생
        //System.out.println(true % 2.0);				//에러 발생


        4. **논리와 문자의 연산**


        //System.out.println(true + 'a');				//에러 발생
        //System.out.println(true - 'a');				//에러 발생
        //System.out.println(true * 'a');				//에러 발생
        //System.out.println(true / 'a');				//에러 발생
        //System.out.println(true % 'a');				//에러 발생


        5. **논리와 문자열의 연산**
        */
        System.out.println("===논리와 문자열의 연산===");
        System.out.println(true + "a"); //문자열 합치기 됨
        System.out.println("");
        //System.out.println(true - "a");				//에러 발생
        //System.out.println(true * "a");				//에러 발생
        //System.out.println(true / "a");				//에러 발생
        //System.out.println(true % "a");				//에러 발생


    }
}
