package VehicleAssignment;

public abstract class Vehicle {
    String model;
    String numberPlate;
    int speed;
    int gasLevel;

    public Vehicle(String carModel, String carNumberPlate, int carSpeed, int gas){
    this.model = carModel;
    this.numberPlate = carNumberPlate;
    this.speed = carSpeed;
    this.gasLevel = gas;
    }


    public void accelerate(){}

    public void stop(){}

    public void gas(){}

}
