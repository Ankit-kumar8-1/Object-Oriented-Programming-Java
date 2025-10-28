class Vehicle{
    void start(){
        System.out.println("Vehicle is Starting ");
    }
}

class Bike extends Vehicle{
    @Override
    void start(){
        System.out.println("Car is starting with key ");
    }
}

class Car extends Vehicle{
    @Override
    void start(){
        System.out.println("Car is starting with self-starting ");
    }
}

public class Problem1 {
    public static void main(String[] args) {
        Bike myBike=new Bike();
        Car myCar =new Car();

        myBike.start();
        myCar.start();
    }
}
