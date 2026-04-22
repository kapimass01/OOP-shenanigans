package VehicleAssignment;

public interface Automobile {
    int MAX_SPEED = 200;
    int NUMBER_OF_WHEELS = 4;
    int MIN_FUEL_LEVEL = 0;
    int MAX_FUEL_LEVEL = 100;

    int getSpeed();
    int getFuel();
    String getModel();
    String getNumberPlate();
    void startEngine(int carSpeed);
    void stopEngine(int carSpeed);


    

}
