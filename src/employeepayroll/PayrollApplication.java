package employeepayroll;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/** Console entry point for the employee payroll application. */
public class PayrollApplication {
    private final Scanner input = new Scanner(System.in);
    private final Map<String, Employee> employees = new LinkedHashMap<>();

    public static void main(String[] args) {
        new PayrollApplication().run();
    }

    private void run() {
        System.out.println("Employee Payroll System");
        boolean running = true;
        while (running) {
            System.out.println("\n1. Add Employee\n2. Apply Leave\n3. Calculate & Generate Payslip\n4. View Employee Details\n5. View All Employees\n6. Exit");
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1 -> addEmployee();
                    case 2 -> applyLeave();
                    case 3 -> printPayslip();
                    case 4 -> viewEmployee();
                    case 5 -> viewAllEmployees();
                    case 6 -> running = false;
                    default -> System.out.println("Choose a number from 1 to 6.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Could not complete request: " + ex.getMessage());
            }
        }
        System.out.println("Goodbye.");
    }

    private void addEmployee() {
        System.out.println("\nEmployee type: 1. Full-time  2. Part-time  3. Intern  4. Contract");
        int type = readInt("Choose type: ");
        if (type < 1 || type > 4) { System.out.println("Invalid employee type."); return; }
        String id = readText("Employee ID: ");
        if (employees.containsKey(id)) { System.out.println("That employee ID already exists."); return; }
        String name = readText("Name: ");
        String department = readText("Department: ");
        LocalDate joinDate = readDate("Join date (YYYY-MM-DD): ");
        double basicSalary = readDouble("Basic salary: ");
        double bonus = readDouble("Bonus: ");
        double tax = readDouble("Tax percentage: ");
        int leaveBalance = readInt("Leave balance (days): ");
        Employee employee;
        switch (type) {
            case 1 -> employee = new FullTimeEmployee(id, name, department, joinDate, basicSalary, bonus, tax, leaveBalance,
                    readDouble("HRA: "), readDouble("DA: "), readDouble("PF deduction: "));
            case 2 -> employee = new PartTimeEmployee(id, name, department, joinDate, basicSalary, bonus, tax, leaveBalance,
                    readDouble("Hourly rate: "), readDouble("Hours worked: "));
            case 3 -> employee = new Intern(id, name, department, joinDate, basicSalary, bonus, tax, leaveBalance,
                    readDouble("Stipend: "));
            default -> employee = new ContractEmployee(id, name, department, joinDate, basicSalary, bonus, tax, leaveBalance,
                    readInt("Contract duration (months): "), readText("Project: "), readDouble("Project bonus: "));
        }
        employees.put(employee.getEmpId(), employee);
        System.out.println("Employee added.");
    }

    private Employee findEmployee() {
        String id = readText("Employee ID: ");
        Employee employee = employees.get(id);
        if (employee == null) System.out.println("No employee found with ID " + id + ".");
        return employee;
    }

    private void applyLeave() {
        Employee employee = findEmployee();
        if (employee == null) return;
        int days = readInt("Leave days to apply for: ");
        if (employee.applyLeave(days)) System.out.println("Leave approved. Remaining balance: " + employee.getLeaveBalance());
        else System.out.println("Leave could not be approved. Check the requested days and available balance (" + employee.getLeaveBalance() + ").");
    }

    private void printPayslip() {
        Employee employee = findEmployee();
        if (employee != null) System.out.println(employee.generatePayslip());
    }

    private void viewEmployee() {
        Employee employee = findEmployee();
        if (employee != null) employee.displayDetails();
    }

    private void viewAllEmployees() {
        if (employees.isEmpty()) { System.out.println("No employees have been added."); return; }
        employees.values().forEach(Employee::displayDetails);
    }

    private String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This value cannot be blank.");
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(input.nextLine().trim()); }
            catch (NumberFormatException ex) { System.out.println("Enter a whole number."); }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(input.nextLine().trim());
                if (Double.isFinite(value)) return value;
                System.out.println("Enter a finite number.");
            } catch (NumberFormatException ex) { System.out.println("Enter a valid number."); }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return LocalDate.parse(input.nextLine().trim()); }
            catch (DateTimeParseException ex) { System.out.println("Enter a valid date in YYYY-MM-DD format."); }
        }
    }
}
