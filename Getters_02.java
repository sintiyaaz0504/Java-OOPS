// 3--------> video Getters and setters
public class Getters_02 {

    public static void main(String[]args){
        Pen p1=new Pen();
        p1.setColor("Blue");
        System.out.println(p1.getColor());
        p1.setTip(5);
        System.out.println(p1.getTip());
    }
}
class Pen{
    private String color;
     private int tip;

    void setColor(String color){ //setters
        this.color=color;
    }

    String getColor(){      // getters
        return this.color;
    }

    int setTip(int tip){   //setter
       return  this.tip=tip;
    }            
                      
    int getTip(){         //getter
        return this.tip;
    }
}