abstract class Bankaccount{
    long balance;
    Bankaccount(long balance){
        this.balance=balance;
    }
    abstract void getAccount();
}

class SavingAccount extends Bankaccount{
    SavingAccount(long balance){
        super(balance);
}@Override
    public void getAccount(){
        if(balance<1000){
            System.out.println("Warning: Low balance in Savings Account! ");
        }   
        else{
            System.out.println("Savings Account Balance: ₹ " + balance);
    } }
}

class Currentaccount extends Bankaccount{
    Currentaccount(long balance){
        super(balance);
    }
    @Override
    public void getAccount(){
        if(balance<1000){
            System.out.println("Warning: Low balance in Current Account! ");
        }   
        else{
            System.out.println("Current  Account Balance: ₹ " + balance);
    } }

}
public class Problem1 {
    public static void main(String[] args) {
        SavingAccount s1=new SavingAccount(100);
        s1.getAccount();
        Currentaccount c1=new Currentaccount(2000);
        c1.getAccount();
    }
}