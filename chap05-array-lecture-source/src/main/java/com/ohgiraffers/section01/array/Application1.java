package com.ohgiraffers.section01.array;

public class Application1 {
    public static void main(String[] args) {
        //배열 선언
        int arr1[]; // int[] 주소를 저장할 참조형 변수 선언
        int[] arr2; // arr1, arr2 참조형 변수 선언 방법

        //배열 할당
        // new : heap영역에 새로운 배열/객체 할당 후 주소 반환
        // int[5] : [int][int][int][int][int] 생성 / index n 0~5 == 0, 1, 2, 3, 4
        arr1 = new int[5]; // heap에 생성된 int[] 주소를 arr1에 대입 / arr1이 int[]을 참조

        // 배열 요소
        arr1[0] = 10;
        arr1[1] = 20;
        arr1[2] = 30;
        arr1[3] = 40;
        arr1[4] = 50;

        for (int i = 0; i < arr1.length; i++) {
            System.out.printf("arr[%d] = %d\n", i, arr1[i]);
        }
        System.out.println();

        System.out.println("==== 향상된 for 문 ====");
        /*for(배열 요소 저장 변수 : 배열명){
            반복 수행 할 코드;
            작성된 배열의 첫 번째 요소[0]부터 마지막 요소[4] 까지 하나씩 순차적으로 변수 저장
        }*/
        for (int i : arr1){
            System.out.printf("i : %d\n", i);
        }

        System.out.println();

        //향상된 for문 + 배열 + 응용 arr1에 저장된 모든 배열 요소의 합 출력
        int sum =0;
        for (int i : arr1){
            sum += i;
        }
        System.out.println("요소의 합 : " + sum);

    }
}
