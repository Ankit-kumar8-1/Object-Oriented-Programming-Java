// class 1 
class Customer {

    private String name;
    private String email;

    Customer(String name ,String email ){
        this.name=name;
        this.email=email;
    }

    void displayCustomerinfo(){
        System.out.println("Customer Details \nname : " + name +"\nemail : "+ email );
    }
}

                   // class 2  
class Order{
    private int orderId;
    private double amount ;
    private boolean ispaid;
    private Customer customer;


    Order(int orderId,double amount ,Customer customer){
        this.orderId=orderId;
        this.amount=amount;
        this.ispaid=false ;
        this.customer = customer;
        applyDiscount();
    }

    private void applyDiscount() {
        if (amount > 1000) {
            double discount = amount * 0.10;
            amount -= discount;
            System.out.println("Discount Applied: ₹" + discount);
            System.out.println("Final Amount after Discount: ₹" + amount);
        }
    }
    public  void makePayment(){
        if(ispaid==false){
            System.out.println(" \nPayment Successful for Order ID : " + orderId); 
            ispaid=true;
            
        }else{
            System.out.println("Order ID " + orderId + " is already paid!");
        }
    }

    public void displayOrderDetails(){
        System.out.println("Order ID :" + orderId +"\nAmount :" + amount );
        System.out.println("Payment Status : "+( ispaid ? "paid "  : "Pending" ));
        customer.displayCustomerinfo();
    }

    public void cancelOrder(){
        if(ispaid==true){
            System.out.println("Sorry this order is not Cancel Now ! because its alreay paid \n");
        }else{
            System.out.println("OrderId : "+ orderId +" Order is Cancel Successfuly ! ");
        }
    }

    public void returnPolicy(){
        if(ispaid==true){
            System.out.println("return allowed ");
        }else{
            System.out.println("Order not paid, so can't be returned! \n ");
        }
    }

    public void exchange(){
        if(ispaid==true){
            System.out.println("Exchange successful!");
        }else {
            System.out.println("Order not paid, so can't be exchanged!");
        }
    }
}

public class Problem3 {

    public static void main(String[] args) {
        Customer c1=new Customer("Ankit ", "ankitksoftware@gmail.com");
        Order o1=new Order(123, 999, c1);
        o1.displayOrderDetails();
        o1.cancelOrder();
        o1.returnPolicy();

        Order o2=new Order(321, 1100, c1);
        o2.makePayment();
        o2.displayOrderDetails();
        o2.returnPolicy();
        o2.exchange();
        

        
        

    }
}
