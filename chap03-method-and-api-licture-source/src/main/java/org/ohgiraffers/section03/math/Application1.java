package org.ohgiraffers.section03.math;

public class Application1 {
    //Java API(Application Programming Interface)
    // - java에서 만들어서 제공하는 기능을 이용

    public static void main(String[] args) {
        //java.lang.Math 클래스 활용
        //Math의 모든 필드, 메서드는 static

        //1. Math.PI
        System.out.println("PI =" + Math.PI);

        //2. Math.abs(값) : 절대 값 / 두 값의 차이를 구할 때 많이 씀
        // - int diff = Math.abs(a - b);   // a와 b가 얼마나 차이 나는지
        System.out.println("-30의 절대 값 : " + Math.abs(-30));

        //3. Math.max(값1, 값2) : 둘 중 큰값을 반환
        System.out.println("10, 20중 큰 값 : " + Math.max(10, 20));

        //4. Math.min(값1, 값2) : 둘 중 작은 값을 반환
        System.out.println("10, 20중 작은 값 : " + Math.min(10, 20));

        //5. Math.random() : 0.0 <= 1.0 범위 사이에 난수 반환(double)
        System.out.println("난수 : " + Math.random());
    }
}
