package com.ohgiraffers.section02.looping;

import java.util.Scanner;

public class C_while {
    //while 단독 사용
    public void testSimpleWhileStatement(){
        // 0 ~ 9 반복
        /*for (int i = 0; i<=9; i++){
            System.out.println(i);
        }*/

        int i = 0;
        while(i <= 9){
           System.out.println(i);
            i++;
        }
    }
    public void testWhileExample1() {
        // 키보드를 문자열로 입력 받아 그대로 출력
        Scanner sc = new Scanner(System.in);
        String input = "";
        // string은 equals
        while (!(input.equals("exit"))){
            System.out.print("문자열을 입력해주세요 : ");
            input = sc.nextLine();
            System.out.println("입력 받은 문자열 : \""+ input +"\" "); // '\' 모양 그대로 인식
        }

    }
    //do-While 무조건 한 번은 실행
    public void testWDoWhileExample1() {
        Scanner sc = new Scanner(System.in);
        String input = "";
        do {
            System.out.print("문자열을 입력해주세요 : ");
            input = sc.nextLine();
            System.out.println("입력 받은 문자열 : \""+ input +"\" ");

        }while (!(input.equals("exit")));
        System.out.println("종료");
    }
}
