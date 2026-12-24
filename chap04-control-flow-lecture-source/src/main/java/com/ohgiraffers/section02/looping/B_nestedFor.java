package com.ohgiraffers.section02.looping;

import java.util.Scanner;

public class B_nestedFor {
    /*중첩 for문*/
    // 1234 1234 1234 출력

    public void printTable(){
        for (int i = 1; i<=3; i++){
            for(int j = 1; j<=4; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // 4321 4321 4321 출력
    public void printtable2(){
        for (int i = 1; i<=3; i++){
            for(int j = 4; j>=1; j--){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    //구구단 출력
    public void printGuguDan(){
        for (int i = 2; i<=9; i++){
            System.out.printf("====== %d 단 ====== \n",i);
            for (int j = 1; j<=9; j++){
                System.out.println(i + " * " + j + " = " + (i*j));
            }
            System.out.println();
        }
    }
    // 별출력
    /* *****
    *  *****
    *  *****
    *  *****
    *  ***** */
    public void printStar(){
        for (int i = 1; i<=5; i++){
            for (int j = 1; j<=5; j++){
                System.out.print('*');
            }
            System.out.println();
        }
    }

    /*  *
     *  **
     *  ***
     *  ****
     *  ***** */
    public void printStar2(){
        Scanner sc = new Scanner(System.in);
        System.out.print("층 입력 : ");
        int n = sc.nextInt();
        for (int i = 1; i<=n; i++){
            for (int j = 1; j<=i; j++){
                System.out.print('*');
            }
            System.out.println();
        }
    }
}
