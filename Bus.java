package VehicleAssignment;

public class Bus extends Vehicle{

    public Bus(String carModel, String carNumberPlate, int carSpeed, int gas) {
        super(carModel, carNumberPlate, carSpeed, gas);
        
    }

    public void accelerate(int amount){
        speed = speed + amount;
        System.out.println(" Bus'Current speed after acceleration: " + speed);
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
