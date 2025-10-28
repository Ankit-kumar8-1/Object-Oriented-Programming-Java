abstract class Animal {
    abstract void walk();

    Animal() {
        System.out.println("you are creating a new animal ");
    }

    void eat() {
        System.out.println("Animal is eats");
    }
}

class Horse extends Animal {

    Horse() {
        System.out.println("creating a horse");
    }

    public void walk() {
        System.out.println("Walks on 4 legs ");
    }
}

class Chicken extends Animal {
    public void walk() {
        System.out.println("Walks on 2 legs ");
    }
}

public class OOPS {
    public static void main(String[] args) {
        Horse horse1 = new Horse();
        horse1.walk();
        horse1.eat();

    }
}