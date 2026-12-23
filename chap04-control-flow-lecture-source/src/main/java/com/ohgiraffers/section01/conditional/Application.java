package com.ohgiraffers.section01.conditional;

public class Application {
    public static void main(String[] args) {
        A_if a_if = new A_if();
        //a_if.testSimpleIfStatement();

        B_ifelse b_ifelse = new B_ifelse();
        //b_ifelse.testSimpleIfElseStatement();

        C_ifElseif c_ifElseif = new C_ifElseif();
        //c_ifElseif.testIfElseIfStatement();

        D_switch d_switch = new D_switch();
        //d_switch.testSimpleSwitchStatement();
        d_switch.improveSimpleSwitchStatement();
    }
}
