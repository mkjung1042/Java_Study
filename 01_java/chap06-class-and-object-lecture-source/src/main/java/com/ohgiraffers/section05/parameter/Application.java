package com.ohgiraffers.section05.parameter;

public class Application {
    public static void main(String[] args) {
        /*메서드 호출 시 전달 가능한 자료형
        *  - 기본 자료형
        *  - 기본 자료형 배열, 클래스 자료형, 클래스 자료형 배열, 가변 인자
        *    (주소 값(reference) 저장)
        * */
        
        ParameterTest pt = new ParameterTest();

        /*메서드 호출 시 전달인자에 작성된 변수는
        변수 자체가 아닌 "저장된 값만 복사" 해서 메서드로 전달*/
        int num = 0;
        pt.testPrimitiveTypeParameter(num);
        System.out.println("num = " + num);

        int[] arr = {1, 2, 3, 4, 5};
        pt.testPrimitiveTypeArrayParameter(arr);
        // 배열 참조 주소 복사되서 전달(얕은 복사)
        System.out.println("arr[0] = " + arr[0]);

        RectAngle r1 = new RectAngle(0, 0);
        pt.testClassTypeParameter(r1); // 주소 복사해서 전달(얕은 복사)
        System.out.println("width : " + r1.getWidth());
        System.out.println("height : " + r1.getHeight());

        //가변인자 확인
        pt.testVariableLengthArrayParameter("정명근", "헬스", "영화", "게임");
        pt.testVariableLengthArrayParameter("홍길동", "카페가기","카피사기","복습하기");
    }
}
