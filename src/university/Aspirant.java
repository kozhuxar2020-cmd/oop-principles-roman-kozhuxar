package university;

public class Aspirant extends Student {
    private String science;

    public Aspirant(){

    }

    public Aspirant(String firstName, String lastNAme, int group, double averageMark, String science) {
        super(firstName, lastNAme, group, averageMark);
        this.science = science;

    }

    public int getScholarship (){
        if (this.averageMark == 5.0) {
            return 7000;
        } else {
            return 4500;
        }

    }

    public String getScience(){
        return this.science;
    }

    public void setScience(String science){
        this.science=science;
    }
    @Override
    public String toString() {
        return super.toString() + ", научная работа: " + science;
    }

}
