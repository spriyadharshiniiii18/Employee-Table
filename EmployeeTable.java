import java.util.Scanner;
class EmployeeTable {
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee(101, "Arjun", 45000),
            new Employee(102, "Bob", 65000),
            new Employee(103, "Sam", 70000)
        };

        System.out.printf("%-10s %-15s %-10s\n", "ID", "Name", "Salary");
        System.out.println("-----------------------------------------");

        for (Employee emp : employees) {
            System.out.printf("%-10d %-15s %-10.2f\n",
                    emp.employeeId, emp.employeeName, emp.salary);
        }
    }
}
class Employee {
    int employeeId;
    String employeeName;
    double salary;

    Employee(int employeeId, String employeeName, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
    }
}
