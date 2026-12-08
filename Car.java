public class Car {
    static int noOfCarsSold;
    int noOfWheels;
    String color ;
    float maxSpeed;
    float currentFuelInLiters;
    int noOfSeats;             // car is just an blueprint whihc is
     Car (String color) {                   // just defining the object ; object is the real value ;
         noOfWheels =4;
        this.color = color;

         maxSpeed =150;
         currentFuelInLiters =2;
         noOfSeats=5;

     }
     static {
         noOfCarsSold =0;
         System.out.println("Im in Static block ");
     }
    {
        noOfCarsSold++;
        System.out.println("I am in Intit block ");
    }

    Car () {                   // just defining the object ; object is the real value ;
      this("Black");
      currentFuelInLiters =5;
    }

public Car start(){
    if(currentFuelInLiters <=0){
        System.out.println("Car is out of fuel ; cannot start ");
    } else if (currentFuelInLiters < 5) {
        System.out.println("Car is in reserved mode , please refuel");
    }
    else {
        System.out.println("Car is started.....bhruhhh....... ");
    }
    return this;

}
    public void drive(){
    currentFuelInLiters--;
            System.out.println("Car is driving ");
            currentFuelInLiters--;

    }

    public void addFuel(float currentFuelInLiters){

         this.currentFuelInLiters += currentFuelInLiters;
    }
    public float getCurrentFuelLevel(){
        return currentFuelInLiters;


    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Im in finzlize");
    }
}
