public class constructorOverloading{
     public static void main(String[]args){
        Student s1=new Student();
        Student s2=new Student("inthiyaz");
        System.out.println(s2.name);
        Student s3=new Student(55);
        System.out.println(s3.roll);

     }
}

class Student{
    String name;
    int roll;

    Student(){
        System.out.println("constructor was called");
    }
    Student(String name){
        this.name=name;
    }
    Student(int roll){
        this.roll=roll;
    }
}
// this is an example of polymorphism