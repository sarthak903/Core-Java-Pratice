package VehicelMAnagementSystem;

public class Car extends Vehicle {

    private int noOfDoors;
    private String fuelType;

    public Car(String brand, String model, int speed, int noOfDoors, String fuelType) {
        super(brand, model, speed);
        this.noOfDoors = noOfDoors;
        this.fuelType = fuelType;
    }
    @Override
    public void displayDetails() {
        super.displayDetails();

        System.out.println("Number of Doors: " + noOfDoors);
        System.out.println("Fuel Type: " + fuelType);
    }


}


