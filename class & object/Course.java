public class Course {

    static int maxCapacity=40;
    String coursename;
    int  enrollment;

    String [] enrolledStuents;

    Course (String courseName){
        this.coursename=courseName;
        this.enrollment=0;
        this.enrolledStuents=new String[maxCapacity];
    }

     

    static void setMaxCapacity(int maxCapacity){
        Course.maxCapacity=maxCapacity;
    }

    void enrolledStuent(String studentName){
        enrolledStuents[enrollment]=studentName;
        enrollment++;

    }

    void unrolleStudent(){
        System.out.println(" student removed");
        enrollment--;
    }

    public static void main(String[] args) {
        Course myCourse=new Course("java");
        System.out.println(myCourse.coursename);
    }

}
