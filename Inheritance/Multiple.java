interface A{
    void show1();
}

interface B{
    void show2();
}

class C implements A,B{
    public void show1(){
        System.out.println("I am interface A");
    }

    public void show2(){
        System.out.println("I am interface B ");
    }
}
public class Multiple {
    public static void main(String[] args) {
        System.out.println( "   OUTPUT : ");
        C object=new C();
        object.show1();
        object.show2();
    }
}
