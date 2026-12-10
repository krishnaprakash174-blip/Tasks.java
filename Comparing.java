import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
    }
}

public class Comparing {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(101, "Krishna", 87000),
            new Employee(102, "Siva", 45000),
            new Employee(103, "Aravind", 58000),
            new Employee(104, "Pavithra", 68000)
        );

        Optional<Employee> lowestPaidEmployee = employees.stream()
            .min(Comparator.comparingDouble(Employee::getSalary));

        lowestPaidEmployee.ifPresentOrElse(
            emp -> System.out.println("Lowest paid employee: " + emp),
            () -> System.out.println("The employee list is empty.")
        );
    }
}