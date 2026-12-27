package EmployeeManagementSystem;

public class Employee {
    private String employeeName;
    private int employeeId;
    private double basicSalary;

    public Employee(String employeeName, int employeeId, double basicSalary) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.basicSalary = basicSalary;


    }
    public void displayDetails(){
        System.out.println("Employee Name :" + employeeName);
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Salary :" + basicSalary);
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getEmployeeId() {
        return employeeId;
    }
}
