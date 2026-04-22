package VehicleAssignment;

public class Sedan extends Vehicle implements Automobile{

    public Sedan(String carModel, String carNumberPlate, int carSpeed, int gas) {
        super(carModel, carNumberPlate, carSpeed, gas);   
    }

     public void accelerate(int amount){
        this.speed += amount;
        System.out.println("New speed after acceleration: "+ this.speed);
    }

    public void stop(int carSpeed){
        carSpeed = 0;
        speed = carSpeed;
        System.out.println("Current speed: "+ speed);

    }

    public void gas( int gas){
        gasLevel += gas;
        System.out.println("Gas level : "+ gasLevel);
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

    public void accelerate(){
        System.out.println("Sedan accelerated");
    }

}
