package com.ohgiraffers.section02.variable;

public class Application1 {
    public static void main(String[] args) {
        /*변수 선언
        *  - 메모리에 값을 저장할 공간을 할당하고 이름을 붙힘
        *  - 자료형 : 변수 할당 시 할당된 크기와 저장된 데이터의 형식
        *
        * [작성법]
        * 자료형 변수명;
        *
        * */

        /*기본 자료형(primitive type)*/

        /*정수형*/
        byte bnum; //1byte
        short snum; //2byte
        int inum; //4byte
        long lnum; //8byte

        /*실수형*/
        float fnum; //4byte
        double dnum; //8byte

        /*문자형*/
        char ch; //2byte

        /*논리형*/
        boolean isTrue; //1byte

        /* 문자열 - 참조 자료형 */
        String str; //기본 자료형 아님

        /* 2. 변수 값 대입
        * -선언(할당)된 변수에 값을 집어 넣는 것
        * -대입 연산사 (=) 사용
        * -A = B -> B를 A 변수에 대입
        *
        * -초기화 : 선언된 변수에 최초로 값을 대입하는 것
        * */

        bnum = 1;
        snum = 2;
        inum = 4;
        lnum = 8L;
        fnum = 4.0f;
        dnum = 8.0;
        ch = 'a';
        isTrue = true;
        str = "Hello World";

        /* 3. 변수 사용*/
        System.out.println("bnum = " + bnum + "\n");
        System.out.println("snum = " + snum + "\n");
        System.out.println("inum = " + inum + "\n");
        System.out.println("lnum = " + lnum + "\n");
        System.out.println("fnum = " + fnum + "\n");
        System.out.println("dnum = " + dnum + "\n");
        System.out.println("ch = " + ch + "\n");
        System.out.println("isTrue = " + isTrue + "\n");
        System.out.println("str = " + str);



    }
}
