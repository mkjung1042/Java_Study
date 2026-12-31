package com.ohgiraffers.section03.stringbuilder;

public class Application1 {
    public static void main(String[] args) {
        //String 불변성 확인
        String str1 = "java";
        System.out.println(System.identityHashCode(str1)); // 주소로 만들어진  해쉬코드 출력

        str1 = str1 + "oracle";
        System.out.println(System.identityHashCode(str1));
        //-> 결과가 다름 / 서로 다른 곳을 참조하는중

        System.out.println("======= StringBuilder =========");
        StringBuilder sb = new StringBuilder();
        System.out.println(System.identityHashCode(sb));

        // StringBuild.append(값) : 값을 제일 뒤에 추가(덧붙이기)
        sb.append("java");
        System.out.println("sb.toString() : " + sb.toString());
        System.out.println(System.identityHashCode(sb));

        sb.append("java"); // 같은 주소값
        System.out.println("sb.toString() : " + sb.toString());
        System.out.println(System.identityHashCode(sb));
    }


}
