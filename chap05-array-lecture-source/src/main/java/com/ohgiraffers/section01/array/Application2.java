package com.ohgiraffers.section01.array;

public class Application2 {
    public static void main(String[] args) {
        //배열 선언 및 할당
        //JVA 메모리 영역 중 heap은 비어있는 상태로 존재 할 수 없음
        // -> 할당 시 각 자료형의 기본 값으로 초기화 되어있음
        //자료형 별 기본 값
        // 정수 / 실수 --> 0, 0L, 0.0f/F, 0.0
        // char --> '\u0000' (유니코드 0)
        // boolear --> false
        // 참조형(ex . String) --> null
        int[] arr = new int[4];

        //향상 for 문으로 초기 값 0 확인
        for(int i : arr){
            System.out.println("i : " + i);
        }

        //참조형 변수에 저장된 "주소" 확인
        //참조형 변수(Reference Variable)
        //- new 연산자에 의해 할당된 공간의 주소를 저장하기 위한 변수
        //- 참조형 변수는 주소를 저장하고 있다는 것을 꼭 기억!!

        int[] iarr = new int[5];
        double[] darr = new double[10];

        // 출력 결과 : [자료형@0x해시코드
        System.out.println("iarr = " + iarr); // [I@77459877
        System.out.println("darr = " + darr); // [D@72ea2f77

        //hashcode() : 객체(배열)의 주소 값을 10진수로 변환하여 생성한 객체의 고유한 정수값을 반환하는 메서드
        System.out.println("iarr.hashcode() : " + iarr.hashCode());
        System.out.println("darr.hashcode() : " + darr.hashCode());

        //배열명.length : 배열의 길이 반환
        //한번 생성된 배열은 길이 변경 못함 --> 새로우 배열 생성. 기존 참조형 변수에 대입
        System.out.println("iarr.length : " + iarr.length);
        System.out.println("darr.length : " + darr.length);


        iarr =  new int[100];
        System.out.println("수정된 iarr.hashcode : "+iarr.hashCode());
        System.out.println("수정된 iarr.length : "+iarr.length);

        //null : 저장된 주소가 없음 / 참조하는 객체가 없음
        //DB의 NULL : 빈 칸(저장된 데이터가 없음)
        iarr = null; // iarr에 아무 배열도 참조하지 않는 null 대입

        //java.lang.NullPointerException  --> 아무것도 참조하지 않는 변수(null)를 이용할 때 발생하는 예외
        System.out.println("수정된 iarr.hashcode : "+iarr.hashCode());
        System.out.println("수정된 iarr.length : "+iarr.length);

    }
}
