package Constructor2;

public class Employee2 {
    int empId;
    String empName;
    double salary;
    Employee2(){
        this(0,"Unknown",0.0);
    }
    Employee2(int empId, String empName){
        this(empId,empName,10000);
    }
    Employee2(int empId, String empName, double salary){
        this.empName = empName;
        this.empId = empId;
        this.salary = salary;
    }
    void displayInfo(){
        System.out.println("Employee ID: "+empId);
        System.out.println("Name: "+empName);
        System.out.println("Salary: "+salary);
        System.out.println();
    }
    public static void main(String[] args) {
        Employee2 e1 = new Employee2();
        Employee2 e2 = new Employee2(101, "Snigdha");
        Employee2 e3 = new Employee2(102, "CNU", 30000);
        
        e1.displayInfo();
        e2.displayInfo();
        e3.displayInfo();
    }
}
