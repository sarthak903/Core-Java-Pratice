package EmployeePayroll;

public class FullTimeEmployee extends Employee {
    private double annualBonus;

    public FullTimeEmployee(String employeeName, int employeeId, double basicSalary, double annualBonus) {
        super(employeeName, employeeId, basicSalary);
        this.annualBonus = annualBonus;
    }

    @Override
    public double calculateSalary() {
        return annualBonus + getBasicSalary();
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Annual Bonus : " + annualBonus);
        System.out.println("Total Salary : " + calculateSalary());

    }
}
