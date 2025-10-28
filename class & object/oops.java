class Pen {
    String color;
    String type;

    public void write() {
        System.out.println("writing ");
    }

    public void printColor() {
        System.out.println(this.color);
    }

}

class Student {
    String name;
    int age;

    public void printInfo() {

        System.out.println("your name is " + this.name);
        System.out.println("your age is : " + this.age);
    }

    Student(Student s2) {
        this.name = s2.name;
        this.age = s2.age;
        System.out.println("constructor called");
    }

    Student() {

    }
}

public class oops {
    public static void main(String[] args) {
        // class 1
        // Pen pen1=new Pen();
        // pen1.color="red";
        // pen1.type="ball";

        // pen1.write();
        // System.out.println(pen1.color);
        // System.out.println(pen1.type);

        // pen1.printColor();
        // Pen pen2=new Pen();
        // pen2.color="black";
        // pen2.printColor();

        // class 2
        Student firstStudent = new Student();

        firstStudent.name = "ankit";
        firstStudent.age = 20;
        Student s2 = new Student(firstStudent);
        s2.printInfo();
        firstStudent.printInfo();
    }
}
