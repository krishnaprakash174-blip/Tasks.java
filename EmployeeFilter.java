import java.util.ArrayList;
import java.util.List;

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

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Employee [ID=" + id + ", Name=" + name + 
               ", Department=" + department + ", Salary=" + salary + "]";
    }
}

public class EmployeeFilter {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Ganesh", "Marketing", 81000));
        employees.add(new Employee(102, "Pradeep", "HR", 63000));
        employees.add(new Employee(103, "Udhaya", "IT", 72000));
        employees.add(new Employee(104, "Kathir", "Finance", 78000));

        System.out.println("Employees whose names start with 'P' :");

        employees.stream()
            .filter(emp -> emp.getName() != null && emp.getName().toUpperCase().startsWith("P"))
            .forEach(System.out::println);
    }
}