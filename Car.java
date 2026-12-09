package gettersetter;

public class Car {
    private String color;//public
    private String model;//public
    private  double fuelevel;
    private long costOfPurchase; // default

    public double getFuelevel() {
        return fuelevel;
    }

    public void setFuelevel(double fuelevel) {
        this.fuelevel = fuelevel;
    }

    public Car(String color, long costOfPurchase, double fuelevel, String model) {
        this.color = color;
        this.costOfPurchase = costOfPurchase;
        this.fuelevel = fuelevel;
        this.model = model;



    }

    public String getColor(){
        return color;
    }

   public void setColor(String color){
        if(color.equals("Yellow")){
            System.out.println("Pagal hai kya");
        }else{

        }
        this.color=color;
    }
    public String getModel(){
        return model;
    }

}
