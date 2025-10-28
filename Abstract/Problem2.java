abstract class Employee {
    String name;
    String id;
    long Salary;

    Employee(String name, String id, long Salary) {
        this.name = name;
        this.id = id;
        this.Salary = Salary;
    }

    abstract void calculateBonus();

    abstract void userDetail();
}

class Manager extends Employee {
    Manager(String name, String id, long Salary) {
        super(name, id, Salary);
    }

    @Override
    public void calculateBonus() {
        Long bonous = (long) (Salary * (20 / 100.0));
        ;
        System.out.println("Bonus of <" + name + ">: ₹<" + bonous + ">");
    }

    @Override
    public void userDetail() {
        System.out.println("name : " + name + ", Id : " + id + ", Salary : " + Salary);
    }

}

class Develover extends Employee {
    Develover(String name, String id, long Salary) {
        super(name, id, Salary);
    }

    @Override
    public void calculateBonus() {
        Long bonous = (long) (Salary * (10 / 100.0));
        ;
        System.out.println("Bonus of <" + name + ">: ₹<" + bonous + ">");
    }

    @Override
    public void userDetail() {
        System.out.println("name : " + name + ", Id : " + id + ", Salary : " + Salary);
    }
}

class Intern extends Employee {
    Intern(String name, String id, long Salary) {
        super(name, id, Salary);
    }

    @Override
    public void calculateBonus() {
        Long bonous = (long) (Salary * (0 / 100.0));
        ;
        if (bonous == 0) {
            System.out.println(" Bonous is not for you , ! Bonus of <" + name + ">: ₹<" + bonous + ">");
        }
    }

    @Override
    public void userDetail() {
        System.out.println("name : " + name + ", Id : " + id + ", Salary : " + Salary);
    }
}

public class Problem2 {

    public static void main(String[] args) {
        Manager m1 = new Manager("Ankit", "123", 10000);
        m1.userDetail();
        m1.calculateBonus();

        Develover d1 = new Develover("Rahul ", "321", 60000);
        d1.userDetail();
        d1.calculateBonus();

        Intern I1 = new Intern("Amit", "987", 90000);
        I1.userDetail();
        I1.calculateBonus();
    }
}