class Car{
    // Instane variables 
    int  noOfWheel;
    String color;
    float maxSpeed;
    float currentFuelInLiters;
    int noOfSeates;
    float fuel;

    // Constructor 
    Car(String color ){
        maxSpeed=220f;
        this.color=color;
        noOfSeates=5;
        noOfWheel=4;
        currentFuelInLiters=2;
    }
    // code blocks 
    {
        System.out.println("i am init blocks");    
    }
    static {
        System.out.println("I am static blocks");
    }
    // multiple constructor
    Car(){
        this.color="blue";
        currentFuelInLiters=2;
    }
     //  methods
    public Car start(){
        if(currentFuelInLiters<=0){
            System.out.println(" car is out of fuel , can not start ");
        }else if(currentFuelInLiters<=5){
            System.out.println("car is in  reserved mode , please refuel  ");
            
        }else{
            System.out.println("car is started ... bruhhhh.....");
        }
        return this;   // this keyword 
     }
    public void drive(){
        currentFuelInLiters--;
        System.out.println("car is driving ");

    }
    public void addfuel(Float fuel){
        currentFuelInLiters+=fuel;
    }
    public float getCurrentFuel(){
        return currentFuelInLiters;
    }
}

