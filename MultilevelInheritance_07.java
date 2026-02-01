// 12----------> video
//   parent class
//        |
//    base class
//        |
//    base class
public class MultilevelInheritance_07 {
    public static void main(String[]args){
          Dog puppy= new Dog();
          puppy.eat();
          puppy.legs=4;
          System.out.println(puppy.legs);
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
    int legs;    
}
// derived class
class Dog extends Mammal{
     String breed;
}


