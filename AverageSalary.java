import java.util.Arrays;
import java.util.List;

class Employee {
    private String name;
    private String department;
    private double salary;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }
}

public class AverageSalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Arjun", "IT", 75000),
            new Employee("Rajan", "Finance", 63000),
            new Employee("Vikram", "HR", 90000),
            new Employee("Sanjay", "IT", 98000)
        );

        double averageSalary = employees.stream()
            .filter(emp -> "IT".equalsIgnoreCase(emp.getDepartment()))
            .mapToDouble(Employee::getSalary)
            .average()
            .orElse(0.0);

        System.out.printf("Average salary in the IT department: $%.2f%n", averageSalary);
    }
}