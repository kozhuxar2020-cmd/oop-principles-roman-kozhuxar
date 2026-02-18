package university;

public class Student {
     private String firstName;
     private String lastNAme;
     private int group;
     protected double averageMark;

     public Student(){

     }

     public Student(String firstName, String lastNAme, int group, double averageMark){
         this.firstName = firstName;
         this.lastNAme = lastNAme;
         this.group = group;
         this.averageMark = averageMark;
     }

     public double getAverageMark(){
         return this.averageMark;
     }

     public void setAverageMark(double averageMark){
         this.averageMark=averageMark;
     }

     public int getScholarship(){
         if(this.averageMark == 5.0) {
             return 5000;
         }else {
             return 3000;
         }
     }

     public void setFirstName(String firstName){
       this.firstName=firstName;
     }

     public String getLastNAme(){
         return this.lastNAme;
     }

     public void setLastNAme(String lastNAme){
         this.lastNAme=lastNAme;
     }

     public int getGroup(){
         return this.group;
     }

     public void setGroup(int group){
         this.group=group;
     }
    @Override
    public String toString(){
        return this.firstName + " " + this.lastNAme + ", группа: " + this.group + ", средний балл: " + this.averageMark;
    }

}
