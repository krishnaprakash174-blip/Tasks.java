import java.util.*;
import java.util.stream.Collectors;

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

public class AverageEmployee {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Rajan", "IT", 87000),
            new Employee("Kamalesh", "HR", 71000),
            new Employee("David", "Finance", 65000),
            new Employee("Christy", "IT", 110000)
        );

        Map<String, Double> avgSalaryByDept = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.averagingDouble(Employee::getSalary)
            ));
        
        Optional<Map.Entry<String, Double>> highestDept = avgSalaryByDept.entrySet().stream()
            .max(Map.Entry.comparingByValue());

        if(highestDept.isPresent()) {
            System.out.printf("Department with highest average salary: %s (%.2f)%n",
                highestDept.get().getKey(), highestDept.get().getValue());
        } else {
            System.out.println("No employee records found.");
        }
    }
}