package com.company.vehicles;
import com.company.professions.Driver;
import com.company.details.Engine;
public class SportCar extends Car {

    private double maxSpeed;

    public SportCar(){

    }

    public SportCar(String brand, String classes, int weight,
                    Driver driver, Engine engine, double maxSpeed) {
        super(brand, classes, weight, driver, engine);
        this.maxSpeed = maxSpeed;
    }

    public double getMaxSpeed(){
        return this.maxSpeed;
    }

    public void setMaxSpeed(double maxSpeed){
        this.maxSpeed=maxSpeed;
    }
    @Override
    public String toString() {
        return super.toString() + "\nМаксимальная скорость: " + maxSpeed + " км/ч";
    }
}
