package com.ohgiraffers.level02.normal;

public class Athlete {
    private String name;
    private int record;

    public Athlete(String name, int record){
        this.name = name;
        this.record =record;
    }

    public int getRecord(){return record;}
    public String getname(){return name;}

}
