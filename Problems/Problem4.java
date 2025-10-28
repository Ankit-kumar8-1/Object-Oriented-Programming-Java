class  Shape{
    void draw(){
        System.out.println("Drawing a shape ");
    }
}
class Circle extends Shape{
    @Override
    void draw(){
        System.out.println("Drawing a circle");
    }
}
class Rectangle extends Shape{
    @Override
    void draw(){
        System.out.println("Drawing a rectangle ");
    }
}
public class Problem4 {

    public static void main(String[] args) {
        Shape S1;
        S1=new Circle();
        S1.draw();

        S1=new Rectangle();
        S1.draw();
    }
}