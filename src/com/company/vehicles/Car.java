package com.company.vehicles;
import com.company.professions.Driver;
import com.company.details.Engine;
public class Car {
    private String brand;
    private String classes;
    private int weight;
    private Driver driver;
    private Engine engine;

    public Car(){}

    public Car(String brand, String classes, int weight, Driver driver, Engine engine){
        this.brand = brand;
        this.classes = classes;
        this.weight = weight;
        this.driver = driver;
        this.engine = engine;
    }
    public void start() {
        System.out.println("Поехали");
    }

    public void stop() {
        System.out.println("Останавливаемся");
    }

    public void turnRight() {
        System.out.println("Поворот направо");
    }

    public void turnLeft() {
        System.out.println("Поворот налево");
    }

    public String getBrand(){
        return this.brand;
    }

    public void setBrand(String brand){
        this.brand=brand;
    }

    public String getClasses(){
        return this.classes;
    }

    public void setClasses(String classes){
        this.classes=classes;
    }

    public int getWeight(){
        return this.weight;
    }

    public void setWeight(int weight){
        this.weight=weight;
    }

    public Driver getDriver(){
        return this.driver;
    }

    public void setDriver(Driver driver){
        this.driver=driver;
    }

    public Engine getEngine(){
        return this.engine;
    }

    public void setEngine(Engine engine){
        this.engine=engine;
    }

    @Override
    public String toString() {
        return "Марка: " + brand + "\nКласс: " + classes + "\nВес: " + weight + "\n" + driver + "\n" + engine;
    }
}
