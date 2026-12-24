package com.ohgiraffers.section03.branching;

public class Application {
    public static void main(String[] args) {
        A_break a_Break = new A_break();
        //a_Break.testSimpleBreakStatement();
        //a_Break.testSimpleBreakStatement2();
        //a_Break.testJumpBreak();

        B_continue b_continue = new B_continue();
        //b_continue.testSimpleContinueStatement();
        //b_continue.testSimpleContinueStatement1();
        //b_continue.testSimpleContinueStatement2();
        b_continue.testJumpContinue();
    }
}
