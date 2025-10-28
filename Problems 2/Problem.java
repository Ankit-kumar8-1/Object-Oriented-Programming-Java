class BankAccount{
    private long accountNumber;
    private long balance;
    
    BankAccount(long accountNumber,long balance ){
        this.accountNumber=accountNumber;
        this.balance=balance;
    }

    public void deposit(long amount ){
        balance+=amount;
        System.out.println("you deposit money : " + amount );
        System.out.println("total balance in your bankaccount :" + balance );
    }

    public void withdraw(long amount){
        if(balance<amount){
            System.out.println("balance is very low ! , you cannot withdraw money ");
        }else{
            balance-=amount;
            System.out.println("withdraw is successful !, withdraw amount : "+  amount );
            System.out.println("Remaining amount :" + balance );
        }
    }
    public void displayCurrentamount(){
        System.out.println("total amount in your account : " + balance);
    }
}
public class Problem {
    public static void main(String[] args) {
        BankAccount bankAccount=new BankAccount(805942, 20000);
        bankAccount.displayCurrentamount();
        bankAccount.withdraw(5000);
        bankAccount.deposit(2000);
        bankAccount.displayCurrentamount();
    }
}