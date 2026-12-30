package com.ohgiraffers.section02.protect;

import com.ohgiraffers.section02.finalkeyword.SuperClass;

public class Child2 { // SuperClass 상속안받음
    public void method(){

        /* SuperClass
        private void test1(){}
        void test2(){}
        protected void test3(){}
        public void test4(){}*/

        SuperClass s = new SuperClass(); // 상속을 안받았으니 객체생성후
        //Child2 클래스는 상속받지 않음 --> protected 접근 불가
        s.test4();
    }
}
