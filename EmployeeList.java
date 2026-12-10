import java.util.*;

class Employee {
    private String name;
    private int id;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

public class EmployeeList {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Krishna"));
        employees.add(new Employee(102, "Sathish"));
        employees.add(new Employee(103, "Arun"));

        List<String> names = new ArrayList<>();
        for(Employee emp : employees) {
            names.add(emp.getName());
        }
        System.out.println("Employee Names: " + names);
    }
}