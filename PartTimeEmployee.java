package EmployeeManagementSystem;

public class PartTimeEmployee extends Employee{
  private int hoursWork;
  private double hourlyRate;


    public PartTimeEmployee(String employeeName, int employeeId, double basicSalary, int hoursWork, double hourlyRate) {
        super(employeeName, employeeId, basicSalary);
        this.hoursWork = hoursWork;
        this.hourlyRate = hourlyRate;
    }
public double calculateTotalSalary(){
        return getBasicSalary() +(hoursWork*hourlyRate);
}
    public void dispalyDetails(){
        System.out.println("Employee Name :" + getEmployeeName());
        System.out.println("Employee ID :" + getEmployeeId());
    }


    }


