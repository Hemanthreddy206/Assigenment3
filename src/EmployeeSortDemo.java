import java.util.*;

// Employee class
class Employee {
    private int id;
    private String name;
    private double salary;

    // Constructor
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Getters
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
        return "Employee { " +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                " }";
    }
}

public class EmployeeSortDemo {
    public static void main(String[] args) {
        // Create a list of employees
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(103, "Hemanth", 50000));
        employees.add(new Employee(101, "Akhil", 75000));
        employees.add(new Employee(102, "Ravi", 60000));

        System.out.println("Before Sorting:");
        for (Employee e : employees) {
            System.out.println(e);
        }

        // Sort by salary using Comparator
        employees.sort(Comparator.comparingDouble(Employee::getSalary));

        System.out.println("\nAfter Sorting by Salary (Ascending):");
        for (Employee e : employees) {
            System.out.println(e);
        }

        // If you want Descending Order
        employees.sort(Comparator.comparingDouble(Employee::getSalary).reversed());

        System.out.println("\nAfter Sorting by Salary (Descending):");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }
}
