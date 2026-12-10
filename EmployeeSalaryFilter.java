import java.util.*;
import java.util.stream.Collectors;

class Employee {
    int empid;
    String empname;
    String empdept;
    int salary;

    Employee(int empid, String empname, String empdept, int salary) {
        this.empid = empid;
        this.empname = empname;
        this.empdept = empdept;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee [ID=" + empid + ", Name=" + empname + ", Dept=" + empdept + ", Salary=" + salary + "]";
    }
}

public class EmployeeSalaryFilter {
    public static void main(String[] args) {
        List<Employee> emp = Arrays.asList(
            new Employee(101, "Krishna", "Developer", 85000),
            new Employee(102, "Kandha", "Testing", 45000),
            new Employee(103, "Gokul", "Data Science", 55000),
            new Employee(103, "Akashh", "DevOps", 65000)
        );
        System.out.println("Employees with salary greater than 50000");

        emp.stream()
            .filter(e -> e.getSalary() > 50000)
            .forEach(System.out::println);
    }
}