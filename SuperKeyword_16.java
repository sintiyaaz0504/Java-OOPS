// super keyword is used to refer immediate parent class object
public class SuperKeyword_16 {
    public static void main(String[]args){
     Horse h1=new Horse();

    }
}

class Animal{
    Animal(){
        System.out.println("Animal constructor is called");

    }
}
class Horse extends Animal {
    Horse(){
        super();//output:-  first animal constructor is called then horse sonstructor is called
        System.out.println("Horse contructor is called");
    }
}
