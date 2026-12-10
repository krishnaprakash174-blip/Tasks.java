import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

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

    public double getSalary() {
        return salary;
    }

    @Override 
    public String toString() {
        return String.format("ID: %d | Name: %-10s | Dept: %-12s | Salary: ₹%,.2f", 
                id, name, department, salary);
    }
}

public class PaidEmployees {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Arjun", "HR", 85000));
        employees.add(new Employee(102, "Sathish", "Finance", 65000));
        employees.add(new Employee(103, "Cheran", "Marketing", 71000));
        employees.add(new Employee(104, "Soundarajan", "IT", 91000));

        List<Employee> topThreeEmployees = employees.stream()   
            .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
            .limit(3)
            .collect(Collectors.toList());

        System.out.println("--- Top 3 Highest-Paid Employees ---");
        topThreeEmployees.forEach(System.out::println);
    }
}