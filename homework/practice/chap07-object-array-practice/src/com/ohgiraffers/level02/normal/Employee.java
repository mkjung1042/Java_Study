package com.ohgiraffers.level02.normal;

public class Employee {
    private String name;
    private int salary;

    public Employee(String name, int salary){
        this.name = name;
        this.salary = salary;
    }

    public int getSalary(){
        return salary;
    }

    public String getName(){
        return name;
    }
}
