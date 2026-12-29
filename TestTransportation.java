package Polymorphism;

public class TestTransportation {
    static void main(String[] args) {
        Car car = new Car();
      //  Vehicle vehicle = new Vehicle();

        Vehicle vcar = new Car();
        Plane plane = new Plane();
     //   casTest(vehicle);
        casTest(car);
       casTest(plane);
     //  Car cVehicle =  (Car) new Vehicle();
      //  Object ref = new Car();
    }
    private static void casTest(Vehicle veh){
        Car cVehicle = (Car) veh;
        //((Car) veh).noOFDoors();
veh.start();
cVehicle.noOFDoors();
    }

}
