package employeepayroll;

import java.time.LocalDate;
import java.util.Objects;

/** Common data and behavior for every employee type. */
public abstract class Employee {
    private final String empId;
    private final String name;
    private final String department;
    private final LocalDate joinDate;
    private final double basicSalary;
    private double bonus;
    private final double taxPercentage;
    private int leaveBalance;

    protected Employee(String empId, String name, String department, LocalDate joinDate,
                       double basicSalary, double bonus, double taxPercentage, int leaveBalance) {
        this.empId = requireText(empId, "Employee ID");
        this.name = requireText(name, "Name");
        this.department = requireText(department, "Department");
        this.joinDate = Objects.requireNonNull(joinDate, "Join date is required");
        this.basicSalary = requireNonNegative(basicSalary, "Basic salary");
        setBonus(bonus);
        if (!Double.isFinite(taxPercentage) || taxPercentage < 0 || taxPercentage > 100) {
            throw new IllegalArgumentException("Tax percentage must be between 0 and 100");
        }
        if (leaveBalance < 0) throw new IllegalArgumentException("Leave balance cannot be negative");
        this.taxPercentage = taxPercentage;
        this.leaveBalance = leaveBalance;
    }

    private static String requireText(String value, String label) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException(label + " cannot be blank");
        return value.trim();
    }

    protected static double requireNonNegative(double value, String label) {
        if (!Double.isFinite(value) || value < 0) throw new IllegalArgumentException(label + " must be non-negative");
        return value;
    }

    public String getEmpId() { return empId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public LocalDate getJoinDate() { return joinDate; }
    public double getBasicSalary() { return basicSalary; }
    public double getBonus() { return bonus; }
    public double getTaxPercentage() { return taxPercentage; }
    public int getLeaveBalance() { return leaveBalance; }

    public void setBonus(double amount) { this.bonus = requireNonNegative(amount, "Bonus"); }

    public boolean applyLeave(int days) {
        if (days <= 0 || days > leaveBalance) return false;
        leaveBalance -= days;
        return true;
    }

    /** Tax is calculated against the employee type's gross earnings. */
    protected double calculateTax(double taxableIncome) {
        return requireNonNegative(taxableIncome, "Taxable income") * taxPercentage / 100.0;
    }

    public double calculateTax() { return calculateTax(basicSalary + bonus); }

    public abstract double calculateNetSalary();
    public abstract String generatePayslip();

    public void displayDetails() {
        System.out.printf("ID: %s | Name: %s | Department: %s | Joined: %s | Basic salary: %.2f | Bonus: %.2f | Tax rate: %.2f%% | Leave balance: %d%n",
                empId, name, department, joinDate, basicSalary, bonus, taxPercentage, leaveBalance);
    }

    protected String payslipHeader(String type) {
        return "========== PAYSLIP ==========" + System.lineSeparator()
                + "Employee type: " + type + System.lineSeparator()
                + "Employee ID: " + empId + System.lineSeparator()
                + "Name: " + name + System.lineSeparator()
                + "Department: " + department + System.lineSeparator()
                + "Join date: " + joinDate + System.lineSeparator();
    }

    protected String payslipAmounts(double gross, double deductions, double tax) {
        return String.format("Gross earnings: %.2f%nOther deductions: %.2f%nTax (%.2f%%): %.2f%nNet salary: %.2f%n",
                gross, deductions, taxPercentage, tax, calculateNetSalary());
    }
}
