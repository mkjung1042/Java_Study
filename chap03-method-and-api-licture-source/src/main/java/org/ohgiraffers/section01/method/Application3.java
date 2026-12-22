package org.ohgiraffers.section01.method;

public class Application3 {
    public static void main(String[] args) {
        Application3 application3 = new Application3();
        // 전달 인자의 타입은 반드시 호출하려는 메서드의 매개변수 타입과 같아야 함
        application3.printAge(10);
        application3.printAge(40);

        application3.introduce("정명근", 24, '남');
    }

    //JavaDoc - 클래스, 메서드 설명
    /**
     *
     * @param age 나이를 의미하는 int 타입 값
     */
    public void printAge(int age){
        //매개변수 int age : 전달받은 int 값을 저장하는 변수
        //age는 현재 메서드(printAge) 에서만 사용가능한 지역변수 범위
        System.out.println("당신의 나이는 "+ age +"살입니다.");
        System.out.println("");
    }

    /**
     * 전달 받는 매개변수 값을 이용해 소개 글을 출력하는 메서드
     * @param name
     * @param age
     * @param gender
     */
    public void introduce(String name, int age, char gender){
        System.out.println("당신의 이름은 " + name + "이고, 나이는 " + age + " 세, 성별은 " + gender + "자 입니다.");
    }
}
