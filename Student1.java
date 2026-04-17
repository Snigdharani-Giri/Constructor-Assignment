package Constructor2;

public class Student1{
    String name;
    int rollNo;
    double marks;

    Student1(String name, int rollNo, double marks){
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }
    void displayInfo(){
        System.out.println("Student Name: "+name);
        System.out.println("Student RollNo: "+rollNo);
        System.out.println("Obtained Makrs: "+marks);
        System.out.println();
    }

    public static void main(String[] args) {
        Student1 s1 = new Student1("Snigdha", 29, 89.90);
        Student1 s2 = new Student1("Anu", 30, 90.10);
        System.out.println("Student Details: ");
        s1.displayInfo();
        s2.displayInfo();
    }
}