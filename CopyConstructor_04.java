// 5--------> video 
public class CopyConstructor_04 {
    public static void main(String[]args){
        Student s1=new Student();
        s1.name="inthiyaz";
        s1.roll=456;
        s1.password="abcd";
        s1.marks[0]=100;
        s1.marks[1]=90;
        s1.marks[2]=80;

        Student s2=new Student(s1); // s1 is copied into s2
        s2.password="xyz";
        s1.marks[2]=100;// if value updated in s1 it also reflects in s2
        for(int i=0;i<3;i++){
            System.out.println(s2.marks[i]);

        }
    }
}
class Student{
    String name;
    int roll;
    String password;
    int marks[];

    Student(Student s1){ // shallow copy constructor(changes reflect)
        marks= new int[3];
        this.name=s1.name;
        this.roll=s1.roll;
        this.marks=s1.marks;
    }
    // Student(Student s1){  // Deep copy constructor
    //     marks=new int[3];
    //     this.name=s1.name;
    //     this.roll=s1.roll;
    //     for(int i=0;i<marks.length;i++){
    //         this.marks[i]=s1.marks[i];
    //     }

    // }

    Student(){
        marks= new int[3];
        System.out.println("constructor was called");
    }
    Student(String name){
        marks= new int[3];
        marks= new int[3];
        this.name=name;
    }
    Student(int roll){
        marks= new int[3];
        this.roll=roll;
    }
}