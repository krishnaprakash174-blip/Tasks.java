import java.util.ArrayList;
import java.util.List;

class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

public class SalaryFilter {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Arjun", 48000));
        employees.add(new Employee("Sathish", 64000));
        employees.add(new Employee("Vikram", 51000));
        employees.add(new Employee("Meera", 63000));

        System.out.println("Employees with salary between 51,000 and 64,000");

        employees.stream()  
            .filter(emp -> emp.getSalary() >= 30000 && emp.getSalary() <= 6000)
            .forEach(emp -> System.out.println("Name: " + emp.getName() + " | Salary: " + emp.getSalary()));
    }
}