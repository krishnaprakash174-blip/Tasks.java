import java.util.ArrayList;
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

    public double getSalary() {return salary;}

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
    }
}

public class HighestSalary {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee(101, "Krishna", 78000),
            new Employee(102, "Kandhan", 58000),
            new Employee(103, "Gokul", 62000),
            new Employee(104, "Akashh", 73000)
        );

        Optional<Employee> highestPaidEmployee = employees.stream()
            .max(Comparator.comparingDouble(Employee::getSalary));
        
        highestPaidEmployee.ifPresentOrElse(
            emp -> System.out.println("Highest Paid Employee: " + emp),
            () -> System.out.println("The employee list is empty.")
        );
    }
}