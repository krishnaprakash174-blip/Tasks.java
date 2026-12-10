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

public class SortEmployeesBySalary {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Krishna", 68000.00));
        employees.add(new Employee(102, "Vaishnavi", 68000.00));
        employees.add(new Employee(103, "Ramya", 41000.00));

        employees.sort(Comparator.comparingDouble(Employee::getSalary));

        System.out.println("Employees sorted by salary (Ascending):");
        for(Employee emp : employees) {
            System.out.println(emp);
        }
    }
}