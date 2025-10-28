
class Shape{
    
    public void area(){
        System.out.println("display area ");
    }
}

class Triangle extends Shape{
    public void area(int l,int b){
        System.out.println(1/2*l*b);
    }
}

class EquilateralTriangle extends Triangle{
    
}



class Inheritance{
    public static void main(String[] args) {
        Triangle Triangle1=new Triangle();
        
        
    }
}