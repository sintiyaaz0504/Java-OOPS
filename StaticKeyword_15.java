public class StaticKeyword_15 {
    public static void main(String[]args){
        Student s1=new Student();
        s1.schoolName="Little flower E M schol";

        Student s2=new Student();
        System.out.println(s2.schoolName); // output:Little flower E M schol

    }
}

class Student{
    String name;
    int roll;

    static String schoolName; // static is common to all object you create
     
    void setName(String name){
         this.name=name;
    }
    String getName(){
        return this.name;
    }

}
