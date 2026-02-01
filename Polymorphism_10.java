// polymorphism ------> compile time(Method overloading)
//      |--------------------> run time (Method overriding)
//below is demonstration for method overloading (same name but different parameters)
public class Polymorphism_10 {
    public static void main(String[]args){
        Calculator calc=new Calculator();
        System.out.println(calc.sum(1,5));
        System.out.println(calc.sum((float)1.5,(float)5.2));
        System.out.println(calc.sum(1,5,8));

    }
}

class Calculator{
    int sum(int a,int b){
        return a+b;
    }
    float sum(float a,float b){
        return a+b;
    }
    int sum(int a,int b,int c){
        return a+b+c;
    }
}
