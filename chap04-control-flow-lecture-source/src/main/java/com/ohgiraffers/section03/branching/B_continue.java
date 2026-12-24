package com.ohgiraffers.section03.branching;

public class B_continue {
    // continue : 다음 반복으로 넘어가기
    public  void testSimpleContinueStatement(){
        for (int i = 0; i < 10; i++) {

            //i가 짝수일 땐 넘어가게,,
            if(i % 2 == 0) continue;
            System.out.println("i = " + i);
        }
    }

    //1부터 100까지 출력되게 하지만 4의 배수 5의 배수 제외후 출력
    public void testSimpleContinueStatement1(){
        for (int i = 1; i <= 100 ; i++) {
            if(i % 4 == 0 || i % 5 ==0){
                continue;
            }
            System.out.println("4의 배수 5의 배수 제외 : " + i);
        }
    }

    //인접한 반복문 continue 여부 확인
    public void testSimpleContinueStatement2(){
        for (int i = 2; i<=9; i++){
            if(i == 5) continue;
            for (int j =1; j<= 9; j++){
                if(j == 5) continue;
                System.out.printf("%d * %d = %d \n",i,j,(i*j));
            }
            System.out.println();
        }
    }

    //중첩 반복문 내에서 Continue문 사용 시 이름을 지정하면
    //같은 이름의 for문까지 jump해서 넘어가게 할 수 있다.
    public void testJumpContinue(){
        label: //for(;;)에 대한 이름 지정
        for (;;){ // 무한 루프 / while 이랑 같음
            for (int i = 0; i < 10; i++) {
                System.out.println(i);
                if(i == 5) continue label;
            }
        }
    }
}
