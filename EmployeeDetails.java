import java.util.Scanner;
public class EmployeeDetails {
    Scanner scan = new Scanner(System.in); 
    int empID;
    String empname;
    float Salary;
    void EmpId(){
          System.out.println("Enter the Employee ID:");
          empID=scan.nextInt();
          scan.nextLine();
    }
    void EmpName(){
        System.out.println("Enter the Employee Name:");
        empname=scan.nextLine();       
    }
    void salary(){
        System.out.println("Enter the Salary:");
        Salary=scan.nextFloat();
    }
    void display(){
         System.out.println("********EMPLOYEE DETAILS*******");
         System.out.println("EMPID:12"+empID);
         System.out.println("EMP NAME:"+empname);
         System.out.println("SALARY:"+Salary);
    }
}
class dis1{
    public static void main(String[] args) {
        prbm2 p2 =new prbm2();
        p2.EmpId();
        p2.EmpName();
        p2.salary();
        p2.display();
    }
}
