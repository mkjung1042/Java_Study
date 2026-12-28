package com.ohgiraffers.section02.looping;

import java.util.Random;
import java.util.Scanner;

public class A_for {
    /*for (초기식; 조건식; 증감식) {
    *   조건식이 true일 때 반복 수행 구문
    * }
    *
    *  - 실행순서 : -> 초기식 -> 조건식 -> 반복수행구문 -> 증감식 -> 조건식 -> 증감식 ....
    * */
    Scanner sc = new Scanner(System.in);

    //단순 for문
    public void testSimpleForStatement(){
        for (int i = 1; i <= 10; i++){
            System.out.println("출력 : " + i);
        }
    }

    //lotto 번호 6개 생성
    public void testForExample1() {
        //Random rand = new Random();

        for(int i = 0; i<=5; i++){
            //1 ~ 45
            int n = (int)(Math.random() * 45)+1;
            System.out.println("난수 : " + n);
        }
    }
    //1 ~ 100 합 출력
    public  void testForExample2(){
        int sum =0;

        for (int i = 1; i<=100; i++){
            sum+=i;
        }
        System.out.println("1 ~ 100까지의 합 : " + sum);
    }

    //1부터 입력된 값까지 합 출력
    public void testForExample3(){

        System.out.print("끝 정수 입력 : ");
        int n = sc.nextInt();
        int sum = 0;

        for(int i = 1; i<=n; i++){
            sum += i;
        }
        System.out.println("1부터 "+n+"까지 의 합 : " + sum);
    }

    //사용자로부터 2개의 값을 입력 받아 작은 값 이상 큰 값이하까지의 합 구하기
    public void testForExample4(){
        System.out.print("첫 번째 정수 입력 : ");
        int n1 = sc.nextInt();

        System.out.print("첫 번째 정수 입력 : ");
        int n2 = sc.nextInt();

        int min, max =0;
        int sum =0;

        if(n1 < n2){
            max = n2;
            min = n1;
        }
        else{
            max = n1;
            min = n2;
        }

        for (int i = min; i<=max; i++){
            sum+=i;
        }
        System.out.println(min + "부터" + max + "까지의 합 : " + sum);
    }

    //사용자로부터 2개의 값을 입력 받아 작은 값 이상 큰 값이하까지의 합 구하기 -버전 2 (Math클래스 사용)
    public void testForExample5(){
        System.out.print("첫 번째 정수 입력 : ");
        int n1 = sc.nextInt();

        System.out.print("첫 번째 정수 입력 : ");
        int n2 = sc.nextInt();

        int min, max =0;
        int sum =0;

        max = Math.max(n1, n2);
        min = Math.min(n1, n2);

        for (int i = min; i<=max; i++){
            sum+=i;
        }
        System.out.println(min + "부터" + max + "까지의 합 : " + sum);
    }
}
