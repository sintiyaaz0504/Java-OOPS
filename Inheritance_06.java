// 10 & 11 ---->
// also single level inheritance
public class Inheritance_06 { 
    public static void main(String[]args){
        Fish shark=new Fish();
        shark.eat();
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
class Fish extends Animal{ // extends to extract animal class
      int fins;

      void swim(){
        System.out.println("swims");
      }
}