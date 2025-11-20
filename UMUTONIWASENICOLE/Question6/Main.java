package Question6;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("=== Payroll Management System (RSSB) - Student ID: 27280 ===\n");

            System.out.print("Enter ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Organization Name: ");
            String orgName = scanner.nextLine();

            System.out.print("Enter Organization Code (min 3 chars): ");
            String orgCode = scanner.nextLine();

            System.out.print("Enter RSSB Number (8 digits): ");
            String rssbNumber = scanner.nextLine();

            System.out.print("Enter Contact Email: ");
            String contactEmail = scanner.nextLine();

            System.out.print("Enter Department Name: ");
            String deptName = scanner.nextLine();

            System.out.print("Enter Department Code (min 3 chars): ");
            String deptCode = scanner.nextLine();

            System.out.print("Enter Manager Name: ");
            String managerName = scanner.nextLine();

            System.out.print("Enter Employee ID (min 1000): ");
            int employeeID = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Full Name: ");
            String fullName = scanner.nextLine();

            System.out.print("Enter Position: ");
            String position = scanner.nextLine();

            System.out.print("Enter Base Salary: ");
            double baseSalary = scanner.nextDouble();

            System.out.print("Is RSSB Registered? (true/false): ");
            boolean rssbRegistered = scanner.nextBoolean();

            System.out.print("Enter Month (1-12): ");
            int month = scanner.nextInt();

            System.out.print("Enter Year: ");
            int year = scanner.nextInt();

            System.out.print("Enter Basic Pay: ");
            double basicPay = scanner.nextDouble();

            System.out.print("Enter Transport Allowance: ");
            double transportAllowance = scanner.nextDouble();

            System.out.print("Enter Housing Allowance: ");
            double housingAllowance = scanner.nextDouble();

            System.out.print("Enter PAYE Tax: ");
            double payeTax = scanner.nextDouble();

            System.out.print("Enter Loan Deduction: ");
            double loanDeduction = scanner.nextDouble();

            System.out.print("Enter Overtime Hours: ");
            double overtimeHours = scanner.nextDouble();

            System.out.print("Enter Overtime Rate: ");
            double overtimeRate = scanner.nextDouble();

            System.out.print("Enter Bonus: ");
            double bonus = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter Payslip Number: ");
            String payslipNumber = scanner.nextLine();

            LocalDate today = LocalDate.now();
            double rssbContribution = basicPay * 0.05;

            Payslip payslip = new Payslip(id, today, today,
                    orgName, orgCode, rssbNumber, contactEmail,
                    deptName, deptCode, managerName,
                    employeeID, fullName, position, baseSalary, rssbRegistered,
                    month, year, today, today,
                    basicPay, transportAllowance, housingAllowance,
                    rssbContribution, payeTax, loanDeduction,
                    overtimeHours, overtimeRate, bonus,
                    payslipNumber, today);

            payslip.generatePayslip();

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + " - Student ID: 27280");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage() + " - Student ID: 27280");
        } finally {
            scanner.close();
        }
    }
}