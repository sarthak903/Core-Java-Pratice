package VehicelMAnagementSystem;

public class VehicelTest {
    static void main(String[] args) {
        Vehicle vehicle = new Vehicle("BMW","X5",360);
        Car car = new Car("BMW","X5",300,5,"Petrol");
        Bike bike =new Bike("Royal Enfield","Classic 350",180,349,true);

        vehicle.accelerate(0);
        vehicle.brake(20);
     //   vehicle.dispalyDetails();

        car.displayDetails();
        bike.displayDetails();




    }
}
