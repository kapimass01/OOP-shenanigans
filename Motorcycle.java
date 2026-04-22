package VehicleAssignment;

public class Motorcycle extends Vehicle{
    public String model;
    public String numberPlate;
    public int speed;
    public int gasLevel;

    public Motorcycle(String carModel, String carNumberPlate, int carSpeed, int gas) {
        super(carModel, carNumberPlate, carSpeed, gas);
        
    }

    public void accelerate(int amount){
        speed += amount;
        System.out.println(" Current speed: " + speed);
    }

    public void stop(int carSpeed){
        carSpeed = 0;
        speed = carSpeed;
        System.out.println("Car speed : " + speed);

    }

    public void gas( int gas){
        gasLevel += gas;
        System.out.println("Gas level : "+ gasLevel);
    }

}
