package VehicelMAnagementSystem;

public class Vehicle {
    private String brand;
    private String model;
    private int speed;

    public Vehicle(String brand, String model, int speed) {
        this.brand = brand;
        this.model = model;
        this.speed = speed;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getSpeed() {
        return speed;
    }
    public void accelerate(int amount){
        if(amount < 0){
            System.out.println("Invalid Speeding amount");
       }else {

            speed = speed + amount;
        }

    }
    public void brake(int amount){
      if(amount <0){
          System.out.println("Invalid breaking amount");
      }



      else if(amount >= speed){
           speed =0;
       }else {


            speed = speed - amount;
       }

    }
    public void displayDetails(){
        System.out.println("Brand Of Vehicle : " + brand);
        System.out.println("Model of Vehicle :" +model);
        System.out.println("Speed of Vehicle :" + speed);

    }
}
