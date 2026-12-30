package com.ohgiraffers.section01.polymorphism;

public class Rabbit extends Animal{
    @Override
    public void eat() {
        System.out.println("토끼는 당근먹기");
    }

    @Override
    public void move() {
        System.out.println("토끼는 잽싸게 뛰어다니기");
    }

    @Override
    public void sleep() {
        System.out.println("토끼는 움크리고 zzz..");
    }

    public void jump(){
        System.out.println("깡총깡총 ~~");
    }
}
