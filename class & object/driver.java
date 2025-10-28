public class driver {

    static int minAgeForDriving=14;
    String name;
    int age=34;

    public boolean isAllowedToDrive(){
        if(age>=18){
            return this.age>=minAgeForDriving;
        }
        return false ;
    }

    
    public static void main(String[] args) {
        // Car myCar=new Car();
        // myCar.addfuel(9f);
        // myCar.drive();
        // myCar.drive();
        
        // myCar.drive();
        // myCar.addfuel(4f);
        // myCar.drive();
        
        // System.out.println(myCar.getCurrentFuel());

        // Car Swift=new Car("Green ");
        // Swift.addfuel(6f);
        // Car startedCar = Swift.start();
        // startedCar.drive();

        

        // driver driver1=new driver();
        // System.out.println(driver1.isAllowedToDrive());

        // Constructor
        Car Swift=new Car("Green ");
        

        Swift.start().drive();
        System.out.println(Swift.color);
        System.out.println(Swift.maxSpeed);

        // second constructor 
        Car thar=new Car();
        System.out.println(thar.color);

        
        


        

    }
}
