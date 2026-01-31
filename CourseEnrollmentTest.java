 
 class CourseEnrollment {
    private String studentName;
    private String courseName;
    private String enrollmentDate;
    private int courseDuration; 
    private double courseFee;

    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public String getCourseName() {
        return courseName;
   }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public String getEnrollmentDate() {
        return enrollmentDate;
    }
    public void setEnrollmentDate(String enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }
    public int getCourseDuration() {
        return courseDuration;
    }
    public double getCourseFee() {
        return courseFee;
    }
    public void setCourseDuration(int courseDuration) {
        if (courseDuration < 0) {
            throw new IllegalArgumentException("Course duration cannot be negative");
        }
        this.courseDuration = courseDuration;
    }
    public void setCourseFee(double courseFee) {
        if (courseFee < 0) {
            throw new IllegalArgumentException("Course fee cannot be negative");
        }
        this.courseFee = courseFee;
    }
        public void displayEnrollmentInfo() {
        System.out.println("Course Enrollment Details :-");
        System.out.println("Student Name    : " + studentName);
        System.out.println("Course Name     : " + courseName);
        System.out.println("Enrollment Date : " + enrollmentDate);
        System.out.println("Course Duration : " + courseDuration + " weeks");
        System.out.println("Course Fee      : " + courseFee+" Rupees");
        System.out.println();
    }
}
    public class CourseEnrollmentTest {
    public static void main(String[] args) {
        CourseEnrollment c1 = new CourseEnrollment();
        c1.setStudentName("Yash");
        c1.setCourseName("Java Programming");
        c1.setEnrollmentDate("10-01-2025");
        c1.setCourseDuration(6);
        c1.setCourseFee(2000);
        CourseEnrollment c2 = new CourseEnrollment();
        c2.setStudentName("Navadeep");
        c2.setCourseName("C progarmming");
        c2.setEnrollmentDate("12-01-2026");
        c2.setCourseDuration(10);
        c2.setCourseFee(500);
        CourseEnrollment c3 = new CourseEnrollment();
        c3.setStudentName("Srihith");
        c3.setCourseName("Python Programming");
        c3.setEnrollmentDate("15-01-2027");
        c3.setCourseDuration(8);
        c3.setCourseFee(1200);

        c1.displayEnrollmentInfo();
        c2.displayEnrollmentInfo();
        c3.displayEnrollmentInfo();
    }
}



   