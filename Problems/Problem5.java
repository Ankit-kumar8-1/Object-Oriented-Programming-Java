class Product{
    void showDetails(){
        System.out.println(" this is general details ");
    }
}

class Electronics extends Product {
    String  Warrenty ;
    Electronics(String  Warrenty){
        this.Warrenty=Warrenty;
    }
    @Override
    void  showDetails(){
        System.out.println("Electronics Product Laptop - Warranty:"+ Warrenty+  "years");
    }
}

class Clothing extends Product {
    String size, fibric;
    Clothing(String size,String fibric){
        this.size=size;
        this.fibric=fibric;
    }
    @Override
    void showDetails (){
        System.out.println("Clothing Product  Kurta - Size: "+ size + ", Fabric:  " +fibric);
    }
}


class Grocery extends Product{
    String expireDate;
    Grocery(String expireDate){
        this.expireDate=expireDate;
}
    @Override
    void showDetails(){
        System.out.println("Grocery product Milk  - Expiry Date: " +  expireDate );
    }
}
public class Problem5 {
    public static void main(String[] args) {
        Product product1;
        product1=new Clothing("34", "silk");
        product1.showDetails();

        product1=new Electronics(" 2 years ");
        product1.showDetails();

        product1=new Grocery("After 2 days  ");
        product1.showDetails();


        
    }
}