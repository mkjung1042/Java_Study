package com.ohgiraffers.section05.parameter;

import java.util.Arrays;

public class ParameterTest {

    //기본 자료형
    public void testPrimitiveTypeParameter(int num) {
        num += 10;
        System.out.println("testPrimitiveTypeParameter : " + num);
    }

    //기본 자료형 배열
    public void testPrimitiveTypeArrayParameter(int[] iarr) {
        iarr[0] = 100;
        System.out.println("testPrimitiveTypeArrayParameter : " + iarr[0]);
    }

    //클래스 자료형 매개변수
    public void testClassTypeParameter(RectAngle rectAngle) {
        rectAngle.setHeight(15);
        rectAngle.setWidth(10);
        System.out.println("testClassTypeParameter : " + rectAngle.getWidth() + " / " + rectAngle.getHeight());
    }

    /*가변 인자
    *  - 전달 인자의 개수가 정해져 있지 않을 경우 사용하는 매개 변수
    *  - 단, 가변 인자는 항상 매개변수 선언부 제일 마지막에 작성*/
    public void testVariableLengthArrayParameter(String name, String...hobby) {
        System.out.println("name : " + name);
        System.out.println("hobby.length : " + hobby.length);
        System.out.println("hobby : " + Arrays.toString(hobby));
    }
}
