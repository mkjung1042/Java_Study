package com.ohgiraffers.section01.polymorphism;

public class Tiger extends Animal{
    @Override
    public void eat() {
        System.out.println("고기 왕~");
    }

    @Override
    public void move() {
        System.out.println("어슬렁어슬렁 움직임");
    }

    @Override
    public void sleep() {
        System.out.println("드르릉 zzz...");
    }

    public void bite(){
        System.out.println("어흥 하며 왕 물기~");
    }
}
