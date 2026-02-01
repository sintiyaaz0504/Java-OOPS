// Abstraction 
    //   1.can`t create objects for abstract classes
    //   2.can have both abstract and non abstract methods
    //   3.can have constructors 
// while initialize the objects the parent class (Animal )constructor is called
//  the sequence call of constructors -->(Animal-->Horse-->Chicken)

public class Abstraction_13 {
    public static void main(String[]args){
       Horse h=new Horse();
       h.eat();
       h.walk();
       System.out.println(h.Color);// output "Brown"

       Chicken c=new Chicken();
       c.eat();
       c.walk();
       System.out.println(c.Color); // output :"Brown" (because constructor is called first parent class)
    }
}
abstract class Animal{
    String Color;
    Animal(){  
        Color="Brown";
    }
    void eat(){ //non abstract method
         System.out.println("Animal eats");
    }
    abstract void walk(); // abstract method it only defines implementation is written in sub classes
}
class Horse extends Animal{
    void changeColor(){
        Color="dark brown";
    }
    void walk(){      // implementation of abstract methos 
        System.out.println("walks on 4 legs");
    }
}
class Chicken extends Animal{
    void changeColor(){
        Color="pink";
    }
    void walk(){
        System.out.println("walks on 2 legs");
    }
}
