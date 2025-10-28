package bank;

public class Account2 {
    public String name;
    protected String email;
    private String passowrd;

    // getter or setter

    public String getpassword() {
        return this.passowrd;
    }

    public void setpassword(String pass) {
        this.passowrd = pass;
    }

    public void show() {
        System.out.println("i am bank.Bank class ");
    }
}
