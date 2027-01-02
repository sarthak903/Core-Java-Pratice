package EmployeePayroll;

public abstract class Employee {
    private String employeeName;
    private int employeeId;
    private double basicSalary;

    public Employee(String employeeName, int employeeId, double basicSalary) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.basicSalary = basicSalary;
    }

    public String getEmployee() {
        return employeeName;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public double getBasicSalary() {
        return basicSalary;
    }
    public abstract double calculateSalary();
public void displayDetails(){
    System.out.println("Name of Employee : " + employeeName);
    System.out.println("Employee ID : " + employeeId);
    System.out.println("Salary of Employee : " + basicSalary);
}
}
