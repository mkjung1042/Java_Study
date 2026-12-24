package com.ohgiraffers.section03.branching;

public class A_break {
    //분기문 : 반복문 수행 중 멈추거나 다음 반복으로 넘어가게함
    //break : 반복문 종료 / 가장 인접한 반복문
    public void testSimpleBreakStatement(){
        int sum = 0;
        int i = 1;

        while(true){
            sum += i;
            i++;
            if(i > 100) break;
        }
        System.out.println("sum = " + sum);
    }

    //인접한 반복문 break 여부 확인
    public void testSimpleBreakStatement2(){
        for (int i = 2; i<=9; i++){
            if(i > 5) break;
            for (int j =1; j<= 9; j++){
                if(j > 5) break;
                System.out.printf("%d * %d = %d \n",i,j,(i*j));
            }
            System.out.println();
        }
    }

    //중첩 반복문 내에서 break문 사용 시 이름을 지정하면
    //같은 이름의 for문까지 jump해서 멈추게 할 수 있다.
    public void testJumpBreak(){
        label: //for(;;)에 대한 이름 지정
        for (;;){ // 무한 루프 / while 이랑 같음
            for (int i = 0; i < 10; i++) {
                System.out.println(i);
                if(i == 5) break label;
            }
        }
    }

}
