class Student {

    // Static keyword
    String name;
    static String schoolName;

    public static void changeSchool() {
        schoolName = "newSchool";
    }
}

public class Statickeyword {
    public static void main(String[] args) {
        Student.schoolName = "SND.public School";
        Student newStudent = new Student();
        newStudent.name = "rohan";
        System.out.println(Student.schoolName);
    }
}
