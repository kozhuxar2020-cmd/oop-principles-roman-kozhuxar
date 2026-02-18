package figura;

public class Circle extends Shape {

    private int x, y;

    public Circle(){

    }

    public Circle(String color, int x, int y){
        super(color);
        this.x=x;
        this.y=y;
    }

    public int getX(){
        return this.x;
    }

    public void setX(int x){
        this.x=x;
    }

    public int getY(){
        return this.y;
    }

    public void setY(int y){
        this.y=y;
    }
    @Override
    public void draw(){
         System.out.println("Рисуем круг. Цвет" + this.getColor() + "\nКоординаты"  + this.x + this.y);
    }

}
