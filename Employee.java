package Corporate;

public class Employee {
    private String employeeName;
    private int employeeId;
    private double basicSalary;

    public Employee(String employeeName, int employeeId, double basicSalary) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.basicSalary = basicSalary;
    }
    public double calculateBonus(){


        return basicSalary /10;

    }
    public double calculateTotalSalary(){
        return basicSalary + calculateBonus();
    }
    public void displayDetails(){
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Basic Salary :" + basicSalary);
        System.out.println("Bonus : " + calculateBonus() );
        System.out.println("Total Salary : " + calculateTotalSalary());
    }
}
