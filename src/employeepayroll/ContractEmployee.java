package employeepayroll;

import java.time.LocalDate;

public class ContractEmployee extends Employee {
    private final int contractDuration;
    private final String project;
    private final double projectBonus;

    public ContractEmployee(String id, String name, String department, LocalDate joinDate,
                            double basicSalary, double bonus, double taxPercentage, int leaveBalance,
                            int contractDuration, String project, double projectBonus) {
        super(id, name, department, joinDate, basicSalary, bonus, taxPercentage, leaveBalance);
        if (contractDuration <= 0) throw new IllegalArgumentException("Contract duration must be positive");
        if (project == null || project.isBlank()) throw new IllegalArgumentException("Project cannot be blank");
        this.contractDuration = contractDuration;
        this.project = project.trim();
        this.projectBonus = requireNonNegative(projectBonus, "Project bonus");
    }

    private double gross() { return getBasicSalary() + projectBonus + getBonus(); }
    public double calculateNetSalary() { return Math.max(0, gross() - calculateTax(gross())); }

    public String generatePayslip() {
        double gross = gross();
        return payslipHeader("Contract") + String.format("Contract duration: %d months%nProject: %s%nBasic salary: %.2f%nProject bonus: %.2f%nBonus: %.2f%n",
                contractDuration, project, getBasicSalary(), projectBonus, getBonus())
                + payslipAmounts(gross, 0, calculateTax(gross)) + "==============================";
    }
}
