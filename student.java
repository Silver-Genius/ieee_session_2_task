/* implement a student class here 
it should have the following properties:
- name 
- age
- grade
- studentID
- major
- gpa
it should also have the following methods:
- a constructor to initialize all properties
- a method to display student information
- a getter and setter for each property
- main method to create a student object (with your information) and display its information
*/

public class student {
    private String name;
    private int age;
    private double grade;
    private String studentID;
    private String major;
    private double gpa;

    public student(String name, int age, double grade, String studentID, String major, double gpa) {
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.studentID = studentID;
        this.major = major;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void displayStudentInfo() {
        System.out.println("=== Student Information ===");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println("Student ID: " + studentID);
        System.out.println("Major: " + major);
        System.out.println("GPA: " + gpa);
        System.out.println("===========================");
    }

    public static void main(String[] args) {
        student student = new student("Omar Ali", 19, 0.00, "61-4157", "MET", 0.00);
        
        student.displayStudentInfo();
    }
} 
