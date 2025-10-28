class Student {
    private String name;
    private long rollNumber;
    private long marks;

    Student(String name,long rollNumber){
        this.name=name;
        this.rollNumber=rollNumber;
        this.marks=0;
    }

    public void setMarks(long marks){
        if(marks >=0 && marks <=100 ){
            this.marks=marks;
        }
    }
    public String  getGrade(){
        if(marks>=90 && marks<=100){
            return "A";
        }else if(marks>=75 && marks <90){
            return "B";
        }else if(marks>=60 && marks <75){
            return " C ";
        }else if(marks>=40 && marks <60){
            return "D";
        }else{
            return "fail";
        }
    }
    public void DisplayInformation(){
        System.out.println("Output : \n"+"Name  : "+ name );
        System.out.println("rollNumber : "+ rollNumber );
        System.out.println("Marks : "+ marks);
        System.out.println("grade : "+ getGrade());
    }
}
public class problem2 {
    public static void main(String[] args) {
        Student s1=new Student("Ankit ", 123);
        s1.setMarks(89);
        s1.DisplayInformation();
    }
}
