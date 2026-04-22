package VehicleAssignment;

public class Main {
    

    public static void main(String[] args) {

        Sedan sedan1 = new Sedan("Subaru", "KSB446G", 40, 60);
        Sedan sedan2 = new Sedan("Toyota", "KBL345Y", 90, 55);
       // Bus bus = new Bus("Nissan", "KBS456D", 50, 70);
        //METHODS
        //overloading
        System.out.println("Sedan's current speed: "+sedan1.getSpeed());
        sedan1.accelerate(50);
        
        
        //overriding
        System.out.println("Sedan 2's current speed: " +sedan2.getSpeed());
        sedan2.accelerate();
        

        

        };
    }

