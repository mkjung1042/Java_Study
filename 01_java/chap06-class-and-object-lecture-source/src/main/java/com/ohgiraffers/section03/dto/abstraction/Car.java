package com.ohgiraffers.section03.dto.abstraction;

public class Car {
    //필드
    private boolean isOn; //시동 여부
    private int speed; // 현재 시속

    //메서드(기능)
    public void startUp(){
        if(isOn){
            System.out.println("이미 시동이 걸려 있습니다");
        }
        else{
            isOn = true;
            System.out.println("시동을 걸었습니다.");
        }
    }

    public void go(){
        if(isOn){
            System.out.println("차가 움직입니다.");
            this.speed += 10;
            System.out.println("현재 차의 시속 : " + speed + "km/h");
        }
        else{
            System.out.println("시동이 걸려 있지 않습니다. 시동을 먼저 걸어주세요.");
        }
    }

    public void stop(){
        if(isOn){
            if(speed > 0){
                System.out.println("브레이크를 밟았습니다");
                this.speed -= 10;
                System.out.println("현재 차의 시속 : " + speed + "km/h");   // 여기로 옮김
            }
            else{
                System.out.println("차가 멈춰 있습니다.");
            }
        }
        else {
            System.out.println("시동이 걸려 있지 않습니다. 시동을 먼저 걸어주세요.");   // go()와 맞춤
        }
    }

    public void turnOff(){
        if (isOn) {
            if(speed > 0){
                System.out.println("달리는 중에는 시동을 끌 수 없습니다");
            }
            else{
                System.out.println("시동을 끕니다");
                isOn = false;
            }
        }
        else {
            System.out.println("이미 시동이 꺼져있는 상태입니다.");
        }
    }

}
