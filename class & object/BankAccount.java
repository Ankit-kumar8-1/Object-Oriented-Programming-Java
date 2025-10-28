class BankAccount {
    long accountNumber;
    static long balance = 10000; 
    long shopping;

    BankAccount(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    BankAccount(long accountNumber, long shopping) {
        this.accountNumber = accountNumber;
        this.shopping = shopping;
        if (accountNumber == 123) {
            balance -= shopping; 
        }}
    void accountDetail() {
        if (accountNumber == 123) {
            System.out.println("Your account number: " + accountNumber);
            System.out.println("Bank balance: " + balance);
        } else {
            System.out.println("You entered the wrong account number.");
        }
    }
    void shoppingDetail() {
        if (accountNumber == 123) {
            System.out.println("\nYour account number: " + accountNumber);
            System.out.println("Before shopping, bank balance: " + (balance + shopping   ));
            System.out.println("Did shopping for this much: " + shopping);
            System.out.println("After shopping, you have: " + balance);
        } else {
            System.out.println("You entered the wrong account number.");
        }
    }
    public static void main(String[] args) {
        BankAccount bankAccount1 = new BankAccount(123);
        bankAccount1.accountDetail();
        BankAccount afterShopping = new BankAccount(123, 1000);
        afterShopping.shoppingDetail();
    }
}
