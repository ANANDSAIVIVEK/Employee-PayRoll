package employeepayroll;

import java.time.LocalDate;

public class Intern extends Employee {
    private final double stipend;

    public Intern(String id, String name, String department, LocalDate joinDate,
                  double basicSalary, double bonus, double taxPercentage, int leaveBalance, double stipend) {
        super(id, name, department, joinDate, basicSalary, bonus, taxPercentage, leaveBalance);
        this.stipend = requireNonNegative(stipend, "Stipend");
    }

    private double gross() { return stipend + getBonus(); }
    public double calculateNetSalary() { return Math.max(0, gross() - calculateTax(gross())); }

    public String generatePayslip() {
        double gross = gross();
        return payslipHeader("Intern") + String.format("Stipend: %.2f%nBonus: %.2f%n", stipend, getBonus())
                + payslipAmounts(gross, 0, calculateTax(gross)) + "==============================";
    }
}
