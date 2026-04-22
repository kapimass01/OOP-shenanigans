package VehicleAssignment;

public class Main {
    

    public static void main(String[] args) {

        Sedan sedan1 = new Sedan("Subaru", "KSB446G", 40, 60);
        Sedan sedan2 = new Sedan("Toyota", "KBL345Y", 90, 55);
        Bus bus = new Bus(null, null, 50, 70);
        //METHODS
        System.out.println(sedan1.getSpeed());
        sedan1.accelerate(50);
        System.out.println(sedan1.getSpeed());
        
        sedan2.accelerate();

        bus.accelerate(50);

        };
    }

