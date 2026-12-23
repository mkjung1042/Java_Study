package org.ohgiraffers.section02.package_and_import;
import java.lang.*;
import org.ohgiraffers.section01.method.Calculator;

public class Application2 {
    // 다른 클래스를 가져와서 사용하기 위해 매번 패키지명 + 클래스명을 반복해서 쓰는 건 비효율
    // 그래서 import를 씀
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.add(10, 10));
    }


}
