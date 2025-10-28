public class Polymorphism {

    // method overloading;

    int a=9;
    int b=3;
    int c=4;

    public void sum(int a,int b){
        System.out.println(a+b);
    }
    public void sum(int a,int b,int c){
        System.out.println(a+b+c);
    }

    public void sum(){
        System.out.println("a : "+a+"b : "+b +"c " + c );
    }
    
    public static void main(String[] args) {
        Polymorphism poly=new Polymorphism();
        poly.sum();
        poly.sum(4, 5);
        poly.sum(2, 3, 5);
        System.out.println();


    }
}