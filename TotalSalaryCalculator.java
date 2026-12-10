import java.util.Arrays;
import java.util.List;

class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }
}

public class TotalSalaryCalculator {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(101, "Kiran", 58000),
            new Employee(102, "Sanjay", 72000),
            new Employee(103, "Sathesh", 68000),
            new Employee(104, "Ramesh", 78000)
        );

        double totalSalary = employees.stream()
                                    .mapToDouble(Employee::getSalary)
                                    .sum();

        System.out.printf("Total Salary Paid: %.2f%n", totalSalary);
    }
}