package Corporate;

public class EmployeeMain {
    static void main(String[] args) {
        Employee emp1 = new Employee("Sarthak Rajhans",1001,30000);
        Employee emp2 = new Employee("Rahul",1002,440000);
        Employee emp3 = new Employee("Amit",1003,50000);
        emp1.displayDetails();
        System.out.println("\n");
        emp2.displayDetails();
        System.out.println("\n");
        emp3.displayDetails();
    }
}
