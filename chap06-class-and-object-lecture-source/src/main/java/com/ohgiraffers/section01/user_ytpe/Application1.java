package com.ohgiraffers.section01.user_ytpe;

public class Application1 {
    public static void main(String[] args) {
        // 사용자 정의 자료형(클래스) 사용하기
        // 작성한 클래스를 이용해서 변수 선언 및 객체 생성
        // 작성법 : 클래스명 변수명 = new 클래스명();
        // 클래스명 변수명 : 특정 클래스로 생성한 객체 주소를 저장할 변수 선언
        // (참조 자료형)
        // new 클래스명() : heap 영역에 클래스에 정의된 내용대로 메모리 할당
        //                 == 객체(instancs) 생성

        //heap 영역은 비어있는 상태로 존재 못함
        // -> JVM이 각 자료형 기본 값 으로 초기화 함
        // java - null : 참조하는 객체가 없다. (주소저장 X)
        Member member = new Member(); // Member 객체 생성 후 주소 참조
        System.out.println("member.id = " + member.id);
        System.out.println("member.pwd = " + member.pwd);
        System.out.println("member.name = " + member.name);
        System.out.println("member.age = " + member.age);
        System.out.println("member.gender = " + member.gender);
        System.out.println("member.hobby = " + member.hobby);
        System.out.println();

        //field에 값 대입
        member.id = "user01";
        member.pwd = "pass01";
        member.name = "홍길동";
        member.age = 20;
        member.gender = '남';
        member.hobby = new String[] {"축구", "볼링", "테니스"};

        System.out.println("member.id = " + member.id);
        System.out.println("member.pwd = " + member.pwd);
        System.out.println("member.name = " + member.name);
        System.out.println("member.age = " + member.age);
        System.out.println("member.gender = " + member.gender);
        System.out.print("member.hobby = ");
        for (int i = 0; i < member.hobby.length ; i++) {
            System.out.print(member.hobby[i] + " ");
        }


    }
}
