//  4-------> video constructors in java

public class Constructor_03 {
     public static void main(String[]args){
        student s1= new student("Inthiyaz");
        System.out.println(s1.name);
     }
}

class student{
    String name;
    int rollno;

    student(String name){ // parameterized constructor
        this.name=name;
    }
}

// student(){  non parameterized constructor
//     System.out.println(name);
// }
