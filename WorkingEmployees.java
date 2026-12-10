import java.util.ArrayList;
import java.util.List;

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

public class WorkingEmployees {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Krishna", "IT"));
        employees.add(new Employee(102, "Savithiri", "HR"));
        employees.add(new Employee(103, "Rohan", "Finance"));
        employees.add(new Employee(104, "Gokul", "IT"));

        long itCountStream = employees.stream()
            .filter(emp -> "IT".equalsIgnoreCase(emp.getDepartment()))
            .count();

        System.out.println("Total employees in IT (Stream): " + itCountStream);

        int itCountLoop = 0;
        for(Employee emp : employees) {
            if("IT".equalsIgnoreCase(emp.getDepartment())) {
                itCountLoop++;
            }
        }

        System.out.println("Total employees in IT (Loop): " + itCountLoop);
    }
}