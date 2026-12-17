import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private double salary;

    // Parameterized constructor to initialize Employee attributes
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void displayDetails() {
        System.out.printf("ID: %d | Name: %s | Salary: %.2f%n", id, name, salary);
    }
}

public class EmployeeManagementApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int count = scanner.nextInt();

        if (count <= 0) {
            System.out.println("Number of employees must be greater than 0.");
            scanner.close();
            return;
        }

        // Array to hold references to Employee objects
        Employee[] employees = new Employee[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1) + ":");
            System.out.print("Employee ID: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume leftover newline

            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Salary: ");
            double salary = scanner.nextDouble();

            // Create each Employee object and store its reference in the array
            employees[i] = new Employee(id, name, salary);
        }

        System.out.println("\n--- Employee Details ---");
        double totalSalary = 0.0;

        for (Employee emp : employees) {
            emp.displayDetails();
            totalSalary += emp.getSalary();
        }

        double averageSalary = totalSalary / employees.length;
        System.out.printf("%nAverage Salary: %.2f%n", averageSalary);

        scanner.close();
    }
}