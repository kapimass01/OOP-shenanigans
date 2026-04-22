package VehicleAssignment;

public class SportsCar extends Vehicle implements Automobile{

    public SportsCar(String carModel, String carNumberPlate, int carSpeed, int gas) {
        super(carModel, carNumberPlate, carSpeed, gas);
        
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public int getFuel() {
        return gasLevel;
    }

    @Override
    public String getModel() {
        return model;
    }

    @Override
    public String getNumberPlate() {
        return numberPlate;
    }

    @Override
    public void startEngine(int carSpeed) {
       speed = carSpeed;
    }

    @Override
    public void stopEngine(int carSpeed) {
      carSpeed = 0;
      speed = carSpeed;
    }

}
