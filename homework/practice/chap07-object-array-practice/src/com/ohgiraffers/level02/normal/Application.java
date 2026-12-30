package com.ohgiraffers.level02.normal;

public class Application {
    public static void main(String[] args) {
        Employee[] employees = new Employee[3];
        employees[0] = new Employee("직원1", 3000);
        employees[1] = new Employee("직원2", 4000);
        employees[2] = new Employee("직원3", 5000);

        int avg = 0;
        int sum =0;

        for (int i = 0; i < employees.length; i++) {
            sum +=employees[i].getSalary();
        }
        avg = sum/ employees.length;
        System.out.println("평균 급여 : " + avg);
    }

}
