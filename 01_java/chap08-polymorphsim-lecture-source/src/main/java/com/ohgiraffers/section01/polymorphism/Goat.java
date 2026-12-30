package com.ohgiraffers.section01.polymorphism;

public class Goat extends Animal{
    @Override
    public void eat() {
        System.out.println("풀먹기");
    }

    @Override
    public void move() {
        System.out.println("절벽 오르내리기");
    }

    @Override
    public void sleep() {
        System.out.println("음메에~~ zzz...");
    }

    public void heading(){
        System.out.println("박치기하기~!");
    }
}
