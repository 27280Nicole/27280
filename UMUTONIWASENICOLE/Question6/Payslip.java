package Question6;

import java.time.LocalDate;

public final class Payslip extends Payroll {
    private String payslipNumber;
    private LocalDate issueDate;

    public Payslip(int id, LocalDate createdDate, LocalDate updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, LocalDate startDate, LocalDate endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   String payslipNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus);
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }

    public String getPayslipNumber() { return payslipNumber; }
    public LocalDate getIssueDate() { return issueDate; }

    public void generatePayslip() {
        System.out.println("\n========================================");
        System.out.println("         PAYSLIP - 27280");
        System.out.println("========================================");
        System.out.println("Payslip Number: " + payslipNumber);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("----------------------------------------");
        System.out.println("ORGANIZATION DETAILS");
        System.out.println("Name: " + getOrgName());
        System.out.println("Code: " + getOrgCode());
        System.out.println("RSSB Number: " + getRssbNumber());
        System.out.println("Email: " + getContactEmail());
        System.out.println("----------------------------------------");
        System.out.println("DEPARTMENT DETAILS");
        System.out.println("Department: " + getDeptName());
        System.out.println("Code: " + getDeptCode());
        System.out.println("Manager: " + getManagerName());
        System.out.println("----------------------------------------");
        System.out.println("EMPLOYEE DETAILS");
        System.out.println("Employee ID: " + getEmployeeID());
        System.out.println("Name: " + getFullName());
        System.out.println("Position: " + getPosition());
        System.out.println("Base Salary: RWF " + getBaseSalary());
        System.out.println("RSSB Registered: " + (isRssbRegistered() ? "Yes" : "No"));
        System.out.println("----------------------------------------");
        System.out.println("PAYROLL PERIOD");
        System.out.println("Month/Year: " + getMonth() + "/" + getYear());
        System.out.println("Period: " + getStartDate() + " to " + getEndDate());
        System.out.println("----------------------------------------");
        System.out.println("SALARY STRUCTURE");
        System.out.println("Basic Pay: RWF " + String.format("%.2f", getBasicPay()));
        System.out.println("Transport Allowance: RWF " + String.format("%.2f", getTransportAllowance()));
        System.out.println("Housing Allowance: RWF " + String.format("%.2f", getHousingAllowance()));
        System.out.println("Overtime: " + getOvertimeHours() + " hrs @ RWF " + getOvertimeRate());
        System.out.println("Overtime Pay: RWF " + String.format("%.2f", getOvertimeHours() * getOvertimeRate()));
        System.out.println("Bonus: RWF " + String.format("%.2f", getBonus()));
        System.out.println("----------------------------------------");
        System.out.println("GROSS SALARY: RWF " + String.format("%.2f", getGrossSalary()));
        System.out.println("----------------------------------------");
        System.out.println("DEDUCTIONS");
        System.out.println("RSSB Contribution (5%): RWF " + String.format("%.2f", getRssbContribution()));
        System.out.println("PAYE Tax: RWF " + String.format("%.2f", getPayeTax()));
        System.out.println("Loan Deduction: RWF " + String.format("%.2f", getLoanDeduction()));
        System.out.println("----------------------------------------");
        System.out.println("TOTAL DEDUCTIONS: RWF " + String.format("%.2f", getTotalDeductions()));
        System.out.println("========================================");
        System.out.println("NET SALARY: RWF " + String.format("%.2f", getNetSalary()));
        System.out.println("========================================");
        System.out.println("Student ID: 27280");
        System.out.println("========================================\n");
    }
}