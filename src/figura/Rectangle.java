package figura;

public class Rectangle extends Shape {
    private int x1, y1, x2, y2;

    public Rectangle(){

    }

    public Rectangle(String color, int x1, int y1, int x2, int y2){
        super(color);
        this.x1=x1;
        this.y1=y1;
        this.x2=x2;
        this.y2=y2;
    }

    public int getX1(){
        return this.x1;
    }

    public void setX1(int x1){
        this.x1=x1;
    }

    public int getX2(){
        return this.x2;
    }

    public void setX2(int x2){
        this.x2=x2;
    }

    public int getY1(){
        return this.y1;
    }

    public void setY1(int y1){
        this.y1=y1;
    }

    public int getY2(){
        return this.y1;
    }

    public void setY2(int y2){
        this.y2=y2;
    }
    @Override
    public void draw() {
        System.out.println("Рисуем прямоугольник. Цвет" + this.getColor() + "\nКоординаты" + this.x1 + this.y1 + this.x2 + this.y2);
    }
}
