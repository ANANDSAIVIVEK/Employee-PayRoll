package employeepayroll;

import java.time.LocalDate;

public class FullTimeEmployee extends Employee {
    private final double hra;
    private final double da;
    private final double pf;

    public FullTimeEmployee(String id, String name, String department, LocalDate joinDate,
                            double basicSalary, double bonus, double taxPercentage, int leaveBalance,
                            double hra, double da, double pf) {
        super(id, name, department, joinDate, basicSalary, bonus, taxPercentage, leaveBalance);
        this.hra = requireNonNegative(hra, "HRA");
        this.da = requireNonNegative(da, "DA");
        this.pf = requireNonNegative(pf, "PF");
    }

    public double calculateNetSalary() {
        double gross = getBasicSalary() + hra + da + getBonus();
        return Math.max(0, gross - pf - calculateTax(gross));
    }

    public String generatePayslip() {
        double gross = getBasicSalary() + hra + da + getBonus();
        return payslipHeader("Full-time") + String.format("Basic salary: %.2f%nHRA: %.2f%nDA: %.2f%nBonus: %.2f%n",
                getBasicSalary(), hra, da, getBonus()) + payslipAmounts(gross, pf, calculateTax(gross)) + "==============================";
    }
}
