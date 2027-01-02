package EmployeePayroll;

public class PartTimeEmployee extends Employee{
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String employeeName, int employeeId, double basicSalary, int hoursWorked, double hourlyRate) {
        super(employeeName, employeeId, basicSalary);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return getBasicSalary() +(hoursWorked*hourlyRate);
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Hours Worked : " + hoursWorked);
        System.out.println("Hourly Rate : " + hourlyRate);
        System.out.println("Total Salary : " + calculateSalary());
    }
}
