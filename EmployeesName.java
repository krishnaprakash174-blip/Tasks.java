import java.util.ArrayList;
import java.util.List;

class Employee {
    private String name;
    private int age;

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

public class EmployeesName {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Pradeep", 26));
        employees.add(new Employee("Rohan", 24));
        employees.add(new Employee("Ranjith", 37));
        employees.add(new Employee("Pavithra", 41));

        System.out.println("Employees with age greater than 27:");

        employees.stream()  
            .filter(emp -> emp.getAge() > 27)
            .map(Employee::getName)
            .forEach(System.out::println);
    }
}