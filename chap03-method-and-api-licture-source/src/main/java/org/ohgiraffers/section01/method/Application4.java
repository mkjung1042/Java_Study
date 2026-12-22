package org.ohgiraffers.section01.method;

public class Application4 {
    public static void main(String[] args) {
        Application4 application4 = new Application4();

        //메서드 호출 후 종류될 때
        //return에 작성된 값이 호출구문이 작성된 곳으로 돌아옴
        int result = application4.testMethod();
        System.out.println("result = " + result);

        System.out.println(application4.twoNumberSum(4.5, 4.5));

    }
    //리턴 타입(반환형)
    // - void : 리턴 값 없음
    // - 기본 자료형 : 메서드가 종료되고 호출한 곳으로 돌아갈 때
    //                기본 자료형 값을 들고 돌아감
    // - String : 메서드가 종료되고 호출한 곳으로 돌아 갈 때 String 들고감
    public int testMethod(){
        return 1234;
    }

    /**
     * 전달 받은 두 실수 합을 구하는 메서드
     * @param num1
     * @param num2
     * @return
     */
    public double twoNumberSum(double num1, double num2){
       return num1 + num2;
    }
}
