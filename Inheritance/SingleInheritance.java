class ShapeProperties { // base class parent classs
    String color = "red";
    int radius;

    public double areaOfCircle(int radius) {
        double area = 0;
        area = 3.14 * (radius * radius);
        return area;
    }

    public long areaOfSquare(int side) {
        long areaS = side * side;
        return areaS;
    }
}

class Triangle extends ShapeProperties { // child class drived class
    public void areaOfSquare() {
        System.out.println("area of circle : ");
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        Triangle circle = new Triangle();
        System.out.println(circle.color);
        System.out.println(circle.areaOfCircle(4));

    }
}