package Polymorphism;

public class Car implements Vehicle{
    public int noOFDoors(){
        return 5;
    }

    @Override
    public void start() {
        System.out.println("Car is starting..");
    }
}
