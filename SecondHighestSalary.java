import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }
}

public class SecondHighestSalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Harish", 68000),
            new Employee("Micheal", 53000),
            new Employee("Stephen", 80000)
        );

        Optional<Double> secondHighestSalary = employees.stream()   
            .map(Employee::getSalary)
            .distinct()
            .sorted(Comparator.reverseOrder())
            .skip(1)
            .findFirst();

        secondHighestSalary.ifPresentOrElse(
            salary -> System.out.println("Second-highest salary: " + salary),
            () -> System.out.println("Second-highest salary not found.")
        );
    }
}