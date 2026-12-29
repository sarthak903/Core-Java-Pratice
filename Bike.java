package VehicelMAnagementSystem;

public class Bike extends Vehicle{
    private int enginceCC;
    private boolean hasGear;

    public Bike(String brand, String model, int speed, int enginceCC, boolean hasGear) {
        super(brand, model, speed);
        this.enginceCC = enginceCC;
        this.hasGear = hasGear;
    }

    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Power of Engine :" + enginceCC);
        System.out.println("Does Bike has Gear :" + hasGear);
    }
}
