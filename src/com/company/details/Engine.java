package com.company.details;

public class Engine {
        private String model;
        private int power;

        public Engine(){

        }

        public Engine(String model, int power){
            this.model = model;
            this.power = power;
        }
        public String getModel(){
            return this.model;
        }
        public void setModel(String model){
            this.model=model;
        }

        public int getPower(){
            return this.power;
        }

        public void setPower(int power){
            this.power=power;
        }
        @Override
        public String toString(){
            return "Производитель: " + model + ", Мощность: " + power;
        }
}
