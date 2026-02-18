package com.company.professions;

public class Driver extends Person{
    private int stage;

    public Driver(){

    }

    public Driver(String name, int stage){
        super(name);
        this.stage = stage;
    }

    public int getStage(){
        return stage;
    }

    public void setStage(int stage){
        this.stage=stage;
    }

    @Override
    public String toString(){
        return "Водитель "+ super.toString() + ", Стаж вождения:" + this.stage + " лет";
    }



}
