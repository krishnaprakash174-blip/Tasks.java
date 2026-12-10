import java.util.Arrays;
import java.util.List;
import java.util.Map;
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

    public String getDepartment() {
        return department;
    }

    @Override 
    public String toString() {
        return "Employee [ID=" + id + ", Name=" + name + ", Salary=" + salary + "]";
    }
}

public class GroupedEmployees {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(101, "Arjun", "IT", 75000),
            new Employee(102, "Balaji", "HR", 62000),
            new Employee(103, "Sathish", "Finance", 68000),
            new Employee(104, "Vikram", "IT", 78000)
        );

        Map<String, List<Employee>> employeesByDept = employees.stream()
            .collect(Collectors.groupingBy(Employee::getDepartment));
        
        employeesByDept.forEach((department, empList) -> {
            System.out.println("Department: " + department);
            empList.forEach(emp -> System.out.println(" " + emp));
            System.out.println();
        });
    }   
}