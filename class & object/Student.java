class Student{
    String name;
    int rollNumber;
    double marks;

    Student(String name,int rollNumber ,double marks){
        this.name=name;
        this.rollNumber=rollNumber;
        this.marks=marks;
    }

    void printDetails(){
        System.out.println("\nyour name is  : "+ name );
        System.out.println("your roll number is : " + rollNumber);
        System.out.println("your marks is :  " + marks );
        System.out.println("-----------------------------\n");
    }

public static void main(String[] args) {
    Student student1=new Student("ankit",1,98);
    Student student2=new Student("rohit", 2, 99);
    student1.printDetails();
    student2.printDetails();
}

}