import java.util.ArrayList;
import java.util.List;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
         return "ID: " + id + " | Name: " + name + " | Dept: " + department + " | Salary: ₹" + salary;
    }
}

public class EmployeeDatabase {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Arjun", "IT", 48000));
        employees.add(new Employee(102, "Priya", "HR", 71000));
        employees.add(new Employee(103, "Kathir", "IT", 96000));
        employees.add(new Employee(104, "Suresh", "Finance", 91000));

        System.out.println("Employees in the IT Department");
        System.out.println("--------------");

        employees.stream()
            .filter(emp->"IT".equalsIgnoreCase(emp.getDepartment()))
            .forEach(System.out::println);
    }
}