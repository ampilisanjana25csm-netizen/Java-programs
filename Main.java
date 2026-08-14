
class Student {
    
    private String name;
    private int rollNo;
    private double cgpa;

    
    public Student(String studentName, int studentRollNo, double studentCgpa) {
        this.name = studentName;    
        this.rollNo = studentRollNo;
        this.cgpa = studentCgpa;
    }

    
    public void displayDetails() {
        System.out.println("Student Name : " + name);
        System.out.println("Roll Number  : " + rollNo);
        System.out.println("CGPA          : " + cgpa);
        System.out.println("   Next Student   ");
    
    }
}


public class Main {
    public static void main(String[] args) {

        Student student1 = new Student("Sanjana", 134, 8.32);
        Student student2 = new Student("Sukanya", 135, 9.15);

        
        System.out.println("--- Student Details ---");
        student1.displayDetails();
        student2.displayDetails();
    }
}
