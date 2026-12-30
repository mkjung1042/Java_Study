package com.ohgiraffers.level02.normal;

public class Application1 {
    public static void main(String[] args) {
        Athlete[] a= new Athlete[3];
        a[0] = new Athlete("선수1", 10);
        a[1] = new Athlete("선수2", 20);
        a[2] = new Athlete("선수3", 15);

        int maxRecord = 0;

        for (int i = 0; i < a.length; i++) {
            if(a[i].getRecord() > maxRecord){
                maxRecord = a[i].getRecord();
            }
        }
        System.out.println("최고 기록: " + maxRecord);
    }
}
