import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override 
    public String toString() {
         return "Employee [ID=" + id + ", Name=" + name + ", Salary=" + salary + "]";
    } 
}

public class SortEmployees {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
            employees.add(new Employee(101, "Krishna", 85000));
            employees.add(new Employee(102, "Kandha", 45000));
            employees.add(new Employee(103, "Gokul", 55000));
            employees.add(new Employee(103, "Akashh", 65000));
        
        List<Employee> sortedEmployees = employees.stream()
            .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
            .toList();

        System.out.println("Employees sorted by salary (Descending):");
        sortedEmployees.forEach(System.out::println);
    }
}