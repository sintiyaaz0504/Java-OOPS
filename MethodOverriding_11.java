// this method overriding (The child class overrides the parent class )

public class MethodOverriding_11{
    public static void main(String[]args){
         Deer d1= new Deer();  // as we are creating object for deer(child class) class it overrides Animal (parent class) and prints eats only grass
         d1.eat();
    }
}

class Animal{
     void eat(){
        System.out.println("eats anything");
    }
}

class Deer extends Animal{
    void eat(){
        System.out.println("eats only grass");
    }
}
