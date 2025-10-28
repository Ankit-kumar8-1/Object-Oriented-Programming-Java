class ShapeProperties{      //base class
    String  color="red";
    int radius;

    public double  areaOfCircle(int radius ){
        double  area=0;
        area=3.14*(radius*radius);
        return area;
    }

    public long areaOfSquare(int side ){
        long areaS=side*side;
        return areaS ;
    }
}
 class  Triangle extends ShapeProperties{    // child class   drived class 
    public void  secondClass( ){
        System.out.println("I am triangle  ");
    }
}
class EquilateralTriangle extends Triangle {
    void show(){
        System.out.println("I am Equilateraltriangle");
    }
}
public class MultiLevel {
    public static void main(String[] args) {
        EquilateralTriangle e1=new EquilateralTriangle();
        e1.secondClass();
        System.out.println(e1.areaOfCircle(5));
        System.out.println(e1.areaOfSquare(10));
    }
}

