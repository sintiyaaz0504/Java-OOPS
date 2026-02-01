// 2---------> video
public class AccessModifier{
    public static void main(String[]args){
        BankAccount myAcc= new BankAccount();
        myAcc.username="Inthiyaz";
        myAcc.setPassword("Inthiyaz123");
        System.out.println(myAcc.username);
      }
}

class BankAccount {
    public String username;
    private String password;// access modifier
    public void setPassword(String pwd){
        password=pwd;
    }
}