import java.util.Scanner;
public class MainClass {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Employee emp = new Employee();
        System.out.print("Enter Employee ID: ");
        emp.setEmpId(sc.nextInt());
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        emp.setEmpName(sc.nextLine());
        System.out.print("Enter Designation: ");
        emp.setDesignation(sc.nextLine());
        System.out.print("Enter Salary: ");
        emp.setSalary(sc.nextDouble());
        emp.displayEmployeeDetails();
    }
}
