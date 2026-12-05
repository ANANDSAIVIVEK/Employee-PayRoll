# Employee Payroll System

A Java console application for managing employee records, leave balances, and payroll. It uses an abstract `Employee` class with full-time, part-time, intern, and contract employee subclasses.

## Requirements

- Java 25 (the Eclipse project is configured for JavaSE-25)
- Eclipse IDE, or a Java 25 JDK

## Run in Eclipse

1. Import the project into Eclipse as an existing Java project.
2. Open `src/employeepayroll/PayrollApplication.java`.
3. Run `PayrollApplication` as a Java application.

The main class is `employeepayroll.PayrollApplication` in the `employeepayroll` module.

## Run from a terminal

From the project root, compile the source files and run the module:

```powershell
javac -d out src/module-info.java src/employeepayroll/*.java
java --module-path out --module employeepayroll/employeepayroll.PayrollApplication
```

## Console menu

1. Add Employee
2. Apply Leave
3. Calculate & Generate Payslip
4. View Employee Details
5. View All Employees
6. Exit

Employee IDs must be unique. Employee records are held in memory and are cleared when the application exits.

## Employee types and payroll calculations

Tax is calculated as `gross earnings × tax percentage ÷ 100`. Net salary is floored at zero.

| Employee type | Gross earnings | Other deduction |
| --- | --- | --- |
| Full-time | Basic salary + HRA + DA + bonus | PF |
| Part-time | Hourly rate × hours worked + bonus | None |
| Intern | Stipend + bonus | None |
| Contract | Basic salary + project bonus + bonus | None |

Net salary is gross earnings minus other deductions and tax. The part-time and intern forms also collect a basic salary to populate the common employee record; their payroll formulas use hourly earnings and stipend respectively.

## Leave

The starting leave balance is entered when an employee is added. A leave request is approved only when the requested number of days is positive and does not exceed the employee's remaining balance. Approved leave is deducted from that balance.

## Project layout

```text
src/
├── module-info.java
└── employeepayroll/
    ├── Employee.java
    ├── FullTimeEmployee.java
    ├── PartTimeEmployee.java
    ├── Intern.java
    ├── ContractEmployee.java
    └── PayrollApplication.java
```
