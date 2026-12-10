import java.util.*;
import java.util.function.BinaryOperator;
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

    public String getName() {return name;}
    public String getDepartment() {return department;}
    public double getSalary() {return salary;}

    @Override
    public String toString() {
        return name + " ($" + salary + ")";
    }
}

public class HighestPaid {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(1, "Priya", "IT", 48000),
            new Employee(2, "Raghav", "HR", 52000),
            new Employee(3, "Sanjay", "Finance", 87000),
            new Employee(4, "Vikram", "IT", 94000)
        );

        Map<String, Optional<Employee>> highestPaidByDept = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
            ));

        highestPaidByDept.forEach((dept, emp) ->
            System.out.println(dept + " -> " + emp.orElse(null))
        );
    }
}