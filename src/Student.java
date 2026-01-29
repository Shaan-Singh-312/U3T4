public class Student {
    private String name;
    private int gradeLevel;
    private String school;

    /* Write the two constructors here, as described above */

    public Student(String n, int grade, String school){
        name = n;
        gradeLevel = grade;
        this.school = school;
    }

    public Student(String n, int grade){
        name =n;
        gradeLevel = grade;

        if (grade > 0) school = "elementary school";
        if (grade > 5) school = "middle school";
        if (grade > 8) school = "high school";
        if (grade > 12 || grade < 1) school = "unknown";

    }

    public String studentInfo() {
        return name + " is in grade " + gradeLevel + " and goes to " + school;
    }
}
