import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

public class Department {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(101, "Aravind", "IT"),
            new Employee(102, "Harish", "HR"),
            new Employee(103, "Rohan", "Finance"),
            new Employee(10, "Meera", "IT")
        );

        Map<String, Long> departmentCount = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.counting()
            ));
        
        departmentCount.forEach((dept,count) ->
            System.out.println(dept + ": " + count)
        );
    }
}