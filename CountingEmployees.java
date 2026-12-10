import java.util.Arrays;
import java.util.List;

class Employee {
    private int id;
    private String name;
    private String department;

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }
}

public class CountingEmployees {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(101, "Krishna", "IT"),
            new Employee(102, "Priya", "HR"),
            new Employee(103, "Ramya", "Finance"),
            new Employee(104, "Keerthi", "IT")
        );

        long itEmployeeCount = employees.stream()
            .filter(emp -> "IT".equalsIgnoreCase(emp.getDepartment()))
            .count();

        System.out.println("Total number of employees in the IT department: " + itEmployeeCount);
    }
}