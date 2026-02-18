package figura;

public abstract class Shape {
    private String color;

    public Shape(){

    }

    public Shape(String color){
        this.color=color;
    }

    public String getColor(){
        return this.color;
    }

    public void setColor(String color){
        this.color=color;
    }

    public abstract void draw();

}
