import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class Employee {
    private int id;
    private String name;
    private String department;

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + calculateSalary() +
                '}';
    }
}

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(int id, String name, String department, double monthlySalary) {
        super(id, name, department);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(int id, String name, String department, double hourlyRate, int hoursWorked) {
        super(id, name, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

class ContractEmployee extends Employee {
    private double contractAmount;

    public ContractEmployee(int id, String name, String department, double contractAmount) {
        super(id, name, department);
        this.contractAmount = contractAmount;
    }

    @Override
    public double calculateSalary() {
        return contractAmount;
    }
}

class EmployeeManager {
    private List<Employee> employees;
    private int idCounter = 1;

    public EmployeeManager() {
        employees = new ArrayList<>();
    }

    public void addFullTimeEmployee(String name, String department, double salary) {
        Employee e = new FullTimeEmployee(idCounter++, name, department, salary);
        employees.add(e);
        System.out.println("Full-time employee added: " + e);
    }

    public void addPartTimeEmployee(String name, String department, double hourlyRate, int hoursWorked) {
        Employee e = new PartTimeEmployee(idCounter++, name, department, hourlyRate, hoursWorked);
        employees.add(e);
        System.out.println("Part-time employee added: " + e);
    }

    public void addContractEmployee(String name, String department, double contractAmount) {
        Employee e = new ContractEmployee(idCounter++, name, department, contractAmount);
        employees.add(e);
        System.out.println("Contract employee added: " + e);
    }

    public void viewAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println("--- All Employees ---");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    public void searchById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                System.out.println("Employee found: " + e);
                return;
            }
        }
        System.out.println("Employee with ID " + id + " not found.");
    }

    public void searchByName(String name) {
        boolean found = false;
        for (Employee e : employees) {
            if (e.getName().equalsIgnoreCase(name)) {
                System.out.println("Employee found: " + e);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employee found with name: " + name);
        }
    }

    public void calculateTotalSalary() {
        double total = 0;
        for (Employee e : employees) {
            total += e.calculateSalary();
        }
        System.out.println("Total salary expense: " + total);
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeManager manager = new EmployeeManager();

        int choice;
        do {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Full-Time Employee");
            System.out.println("2. Add Part-Time Employee");
            System.out.println("3. Add Contract Employee");
            System.out.println("4. View All Employees");
            System.out.println("5. Search Employee by ID");
            System.out.println("6. Search Employee by Name");
            System.out.println("7. Calculate Total Salary Expense");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String ftName = sc.nextLine();
                    System.out.print("Enter department: ");
                    String ftDept = sc.nextLine();
                    System.out.print("Enter monthly salary: ");
                    double salary = sc.nextDouble();
                    manager.addFullTimeEmployee(ftName, ftDept, salary);
                    break;

                case 2:
                    System.out.print("Enter name: ");
                    String ptName = sc.nextLine();
                    System.out.print("Enter department: ");
                    String ptDept = sc.nextLine();
                    System.out.print("Enter hourly rate: ");
                    double rate = sc.nextDouble();
                    System.out.print("Enter hours worked: ");
                    int hours = sc.nextInt();
                    manager.addPartTimeEmployee(ptName, ptDept, rate, hours);
                    break;

                case 3:
                    System.out.print("Enter name: ");
                    String cName = sc.nextLine();
                    System.out.print("Enter department: ");
                    String cDept = sc.nextLine();
                    System.out.print("Enter contract amount: ");
                    double contractAmount = sc.nextDouble();
                    manager.addContractEmployee(cName, cDept, contractAmount);
                    break;

                case 4:
                    manager.viewAllEmployees();
                    break;

                case 5:
                    System.out.print("Enter employee ID: ");
                    int id = sc.nextInt();
                    manager.searchById(id);
                    break;

                case 6:
                    System.out.print("Enter employee name: ");
                    String name = sc.nextLine();
                    manager.searchByName(name);
                    break;

                case 7:
                    manager.calculateTotalSalary();
                    break;

                case 8:
                    System.out.println("Exiting Employee Management System. Thank you.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
