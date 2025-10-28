interface Animal1 {
    int eyes = 2;

    void walk1();
}

class Horse3 implements Animal1 {

    public void walk1() {
        System.out.println("walks on 4 legs ");
    }
}

public class interfaces {
    public static void main(String[] args) {
        Horse horse1 = new Horse();
        horse1.walk();
    }
}
