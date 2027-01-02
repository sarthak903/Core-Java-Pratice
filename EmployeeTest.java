package EmployeePayroll;

public class EmployeeTest {
    static void main(String[] args) {
        FullTimeEmployee fullTimeEmployee = new FullTimeEmployee("Sarthak",
                102,35000,6000);
        FullTimeEmployee fullTimeEmployee1 = new FullTimeEmployee("Rahul",
                103,40000,5000);
        PartTimeEmployee partTimeEmployee1 = new PartTimeEmployee("karan",
                104,15000,4,500);
        PartTimeEmployee partTimeEmployee2 = new PartTimeEmployee("Raj",
                105,20000,5,500);

Employee[] employees = new Employee[4];
employees[0] = fullTimeEmployee;
employees[1] = fullTimeEmployee1;
employees[2] = partTimeEmployee1;
employees[3] = partTimeEmployee2;
for(int i = 0;i< employees.length;i++){
    employees[i].displayDetails();
    System.out.println("Total Salary: " + employees[i].calculateSalary());
}
    }
}
