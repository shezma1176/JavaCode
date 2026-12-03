abstract class vehicle{
    private String make;
    private String model;
    private int year;
    
    public vehicle(String make, String model, int year){
        this.make = make;
        this.model = model;
        this.year = year;
    }
    
    public abstract void drive();
}

class Car extends vehicle{
    private int numDoors;
    
    public Car(String make, String model, int year, int numDoors){
        super(make, model, year);
        this.numDoors = numDoors;
    }
    
    @Override
    
    public void drive(){
        System.out.println("Driving car...");
    }
    
    public int getNumDoors(){
        return numDoors;
    }
}

class Truck extends vehicle{
    private int payloadCapacity;
    
    public Truck(String make, String model, int year, int payloadCapacity){
        super(make, model, year);
        this.payloadCapacity = payloadCapacity;
    }
    
    @Override
    
    public void drive(){
        System.out.println("Driving Truck...");
    }
    
    public int getPayloadCapacity(){
        return payloadCapacity;
    }
}

public class Vehicle{
    public static void main(String[] args){
        vehicle car = new Car("Toyota", "Camry", 2023, 4);
        vehicle truck = new Truck("Ford", "F-150", 2023, 2000);
        
        car.drive();
        truck.drive();
    }
}
