package com.ohgiraffers.section03.copy;

import java.util.Arrays;

public class Application1 {
    public static void main(String[] args) {
        //얕은 복사 : 주소만 복사하여 같은 객체(배열) 참조
        int[] origin = {1, 2, 3, 4, 5};
        //얕은 복사 적용
        int[] copy = origin;
        //hashcode 확인
        System.out.println("origin = " + origin.hashCode());
        System.out.println("copy = " + copy.hashCode());

        //배열의 저장된 값 확인
        //Array.tiString() : 배열을 하나의 문자열로 만들어서 반환
        System.out.println("origin = " + Arrays.toString(origin));
        System.out.println("copy = " + Arrays.toString(copy));

        origin[0] = 100; //copy까지 바뀜
        System.out.println("origin = " + Arrays.toString(origin));
        System.out.println("copy = " + Arrays.toString(copy));


    }
}
