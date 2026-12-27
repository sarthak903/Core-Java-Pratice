package EmployeeManagementSystem;

public class FullTimeEmployee extends Employee{
    private double annualBonus;
    public FullTimeEmployee(String employeeName , int employeeId , double basicSalary , double annualBonus){

        super(employeeName,employeeId,basicSalary);
        this.annualBonus=annualBonus;



        }
        public double calculateTotalSalary(){
        return getBasicSalary()+annualBonus;
        }
        public void dispalyDetails(){
            System.out.println("Employee Name :" + getEmployeeName());
            System.out.println("Employee ID :" + getEmployeeId());
        }
    }



