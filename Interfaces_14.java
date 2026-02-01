// interface is a bluprint of a class
//uses of interfaces 
//    1.implements multiple inheritance
//    2.can achieve full abstraction
public class Interfaces_14 {
    public static void main(String[]args){
        Queen q1=new Queen();
        q1.moves();
    }
}

interface ChessPlayer {
    void moves();   // 100% abstraction achieved here
}
class Queen implements ChessPlayer{
    public void moves(){   // implements the moves
        System.out.println("up,down,left,right,diagonal");
    }
}
class Hook implements ChessPlayer{
    public void moves(){
        System.out.println("up,down");
    }
}
class King implements ChessPlayer{
    public void moves(){
        System.out.println("up,down,left,right,");
    }
}





