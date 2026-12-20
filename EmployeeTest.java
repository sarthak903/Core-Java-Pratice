package EmployeeDetails;

public class EmployeeTest {
    static void main(String[] args) {
        Employee emp = new Employee("Sarthak",21,20000);
        System.out.println(emp.getEmployeeDetails());
        emp.setName("Mangesh");
        System.out.println(emp.getEmployeeDetails());

    }
}
