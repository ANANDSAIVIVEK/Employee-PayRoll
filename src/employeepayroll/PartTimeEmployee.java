package employeepayroll;

import java.time.LocalDate;

public class PartTimeEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public PartTimeEmployee(String id, String name, String department, LocalDate joinDate,
                            double basicSalary, double bonus, double taxPercentage, int leaveBalance,
                            double hourlyRate, double hoursWorked) {
        super(id, name, department, joinDate, basicSalary, bonus, taxPercentage, leaveBalance);
        this.hourlyRate = requireNonNegative(hourlyRate, "Hourly rate");
        this.hoursWorked = requireNonNegative(hoursWorked, "Hours worked");
    }

    private double gross() { return hourlyRate * hoursWorked + getBonus(); }
    public double calculateNetSalary() { return Math.max(0, gross() - calculateTax(gross())); }

    public String generatePayslip() {
        double gross = gross();
        return payslipHeader("Part-time") + String.format("Hourly rate: %.2f%nHours worked: %.2f%nBonus: %.2f%n",
                hourlyRate, hoursWorked, getBonus()) + payslipAmounts(gross, 0, calculateTax(gross)) + "==============================";
    }
}
