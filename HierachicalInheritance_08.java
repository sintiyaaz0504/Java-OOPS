// 13-------> video
//      Base class
//      /       \
// Derived class Derived class
public class HierachicalInheritance_08 {
    public static void main(String[]args){
          Bird b1=new Bird();
          b1.eat();
          b1.color="Brown";
          System.out.println(b1.color);
    }
    
}
//base class or parent class
class Animal{
    String color;
    void eat(){
        System.out.println("eats");
    }
    void breathe(){
        System.out.println("breathes");
    }
}
//derived class or child class
class Mammal extends Animal{
    void walk(){
        System.out.println("walks");
    }
}
// derived class
class Fish extends Animal{
    void swim(){
        System.out.println("swims");
    }
}
// derived class
class Bird extends Animal{
    void fly(){
        System.out.println("flies");
    }
}


