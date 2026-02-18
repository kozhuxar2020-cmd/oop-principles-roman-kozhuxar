package com.company.vehicles;
import com.company.professions.Driver;
import com.company.details.Engine;
public class Lorry extends Car{
    private int load;

    public Lorry(){

    }

    public Lorry(String brand, String classes, int weight, Driver driver, Engine engine, int load) {
        super(brand, classes, weight, driver, engine);
        this.load = load;
    }

    public int getLoad(){
        return this.load;
    }

    public void setLoad(int load){
        this.load=load;
    }
    @Override
    public String toString() {
        return super.toString() + "\nГрузоподъемность: " + load + " тон";
    }
}
