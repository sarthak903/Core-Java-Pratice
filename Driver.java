public class Driver {

    static int minAgeForDriving =18;

    String  name ;
    int age;
    String dateOfLicense;
    static void main() {
//        Car myCar = new Car();
//        myCar.addFuel(6);
//        myCar.drive();
//        myCar.drive();
//        myCar.drive();
//        myCar.addFuel(6);
//        myCar.drive();
//        System.out.println(myCar.getCurrentFuelLevel());
        Car swift = new Car( );
        Car thar = new Car();
        swift = null;
//        swift.addFuel(6);
        Car startCar =  swift.start();
        swift.drive();
        System.out.println(swift.color);
        System.out.println(swift.noOfWheels);
        System.out.println(swift.currentFuelInLiters);



//        Driver myDriver = new Driver();
//        myDriver.dateOfLicense = "1/jan 20206";
//        System.out.println(minAgeForDriving);
    }
}
