// thus interfaces implements multiple inheritance
//class----> extends || interface----->implements
public class MultipleInheritance {
    public static void main(String[]args){
        Bear b1=new Bear();
        b1.eats();
        b1.breathe();
    }
}

interface Herbivore{
    void eats();
}
interface carnivore{
    void breathe();
}
class Bear implements Herbivore,carnivore{
    public void eats(){
        System.out.println("eats grass (herbivore)");
    }
    public void breathe(){
        System.out.println("the bear can breathe");
    }
}
