package com.ohgiraffers.section02.protect;

import com.ohgiraffers.section02.finalkeyword.SuperClass;

public class Child extends SuperClass { // SuperClass 상속받음
    public void method(){

       /* SuperClass
        private void test1(){}
        void test2(){}
        protected void test3(){}
        public void test4(){}*/

        //test1(); private여서 접근 불가
        //test2(); defailt여서 접근 불가

        test3(); // protected
        test4(); // public

    }
}
