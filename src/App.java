import com.company.details.Engine;
import com.company.professions.Driver;
import com.company.professions.Person;
import com.company.vehicles.Car;
import com.company.vehicles.Lorry;
import com.company.vehicles.SportCar;
import figura.Circle;
import figura.Rectangle;
import university.Aspirant;
import university.Student;
import figura.Shape;
public class App {

    public static void main(String[] args) {

       System.out.println("--- Авто ---");
        Driver driver = new Driver("Петров", 25);
        Engine engine = new Engine("Audi",210 );

        Driver driver2 = new Driver("Афанасьев", 10);
        Engine engine2 = new Engine("LADA",106 );

        SportCar sportCar = new SportCar("Ferrari", "Спорт", 1400, driver, engine, 340);

        Lorry lorry = new Lorry("Газель", "Грузовой", 9000, driver2, engine2, 5);

        System.out.println("\nСпорткар");
        System.out.println(sportCar);

        sportCar.start();
        sportCar.turnRight();
        sportCar.turnLeft();
        sportCar.stop();


        System.out.println("\nГрузовик");
        System.out.println(lorry);

        System.out.println("--- Университет ---");

        Student[] students = new Student[5];
        students[0] = new Student("Дима", "Иванов", 32, 3.0);
        students[1] = new Student("Игорь", "Сазанов", 32, 4.7);
        students[2] = new Student("Сергей", "Трофимов", 12, 5);
        students[3] = new Aspirant("Максим", "Волков", 12, 5, "Экономический анализ");
        students[4] = new Aspirant("Никита", "Волков", 12, 5, "История");
        System.out.println();
         for (Student stu:students){

             System.out.println(stu);
             System.out.println("Стипендия: " + stu.getScholarship() + " руб.\n");
         }

        System.out.println("--- Фигуры ---");

        Shape[] shapes = new Shape[4];
        shapes[0] = new Circle(" Red", 1, 1);
        shapes[1] = new Circle(" Blue", 3, 4);
        shapes[2] = new Rectangle(" Blue", 3, 4, 3, 5);
        shapes[3] = new Rectangle(" Red", 3, 3, 3, 3);
        for (Shape shape : shapes) {
            shape.draw();
        }


    }

}