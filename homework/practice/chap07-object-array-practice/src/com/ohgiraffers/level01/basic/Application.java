package com.ohgiraffers.level01.basic;

public class Application {
    public static void main(String[] args) {
        Student[] students = new Student[3];
        students[0] = new Student("학생1", 90);
        students[1] = new Student("학생2", 80);
        students[2] = new Student("학생3", 70);

        for (int i = 0; i < students.length; i++) {
            System.out.println("이름 : " + students[i].getName() + ", 점수 : " + students[i].getScore());
        }
    }
}
