class Paint{                            // base class
    String houseColor;
    int  floar;

    public void houseColor1(String houseColor){
        this.houseColor=houseColor;
        System.out.println("you house color is "+ houseColor );
    }
}
class house1 extends Paint{                    // drive class
    void room1(){
        System.out.println("The coloring of Room 1 is complete ");
    }

    void room2(){
        System.out.println("The coloring of Room 2 is complete");
    }
}
class house2 extends Paint{ 
    void show(){
        System.out.println("i am house 2");
    }                        //drive class

}
public class Hierarchial {
    public static void main(String[] args) {
        house1 h1=new house1();
        h1.houseColor1("yellow");
        h1.room1();
        h1.room2();
        house2 h2=new house2();
        h2.houseColor1("green ");
    }
}
