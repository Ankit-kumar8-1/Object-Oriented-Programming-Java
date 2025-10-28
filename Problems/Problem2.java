class Animal{
    void makeSound(){
        System.out.println("Animals makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound(){
        System.out.println("Dog barks");
    }
}

class Puppy extends Dog{
    @Override
    void makeSound(){
        System.out.println("puppy yelps");
    }
}

public class Problem2 {
    public static void main(String[] args) {
        Puppy mPuppy=new Puppy();
        mPuppy.makeSound();
    }
}
