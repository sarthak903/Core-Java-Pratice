package EmployeeManagementSystem;

public class Test {
    static void main(String[] args) {
        FullTimeEmployee emp = new FullTimeEmployee("Sarthak",101,50000,10000);
        PartTimeEmployee emp2 = new PartTimeEmployee("Rahul",102,15000,3,500);
      emp.dispalyDetails();
        System.out.println("Total Salary :"+ emp.calculateTotalSalary());
        System.out.println("\n");
      emp2.dispalyDetails();
      System.out.println("Total Salary of PartTime Worker is :" +emp2.calculateTotalSalary());
    }
}
