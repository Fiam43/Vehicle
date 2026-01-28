interface Vehicle {
    void changeGear(int a);
    void speedUp(int a);
    void applyBrakes(int a);
}
class Bicycle implements Vehicle {
    int speed;
    int gear;
    
    @Override
    public void changeGear(int newGear) {
        gear = newGear;
    }

    @Override
    public void speedUp(int increment) {
        speed = speed + increment;
    }

    @Override
    public void applyBrakes(int decrement) {
        speed = speed - decrement;
    }
    public void printStates() {
        System.out.println("speed: " + speed + " gear: " + gear);
    }
}

class Car implements Vehicle {

    int speed;
    int gear;
    @Override
    public void changeGear(int newGear) {
        gear = newGear;
    } 
    @Override
    public void speedUp(int increment) {
        speed = speed + increment;
    }
    @Override
    public void applyBrakes(int decrement) {
        speed = speed - decrement;
    }

    public void printStates() {
        System.out.println("speed: " + speed + " gear: " + gear);

    }
}

class Main {
    public static void main(String[] args) {
        Bicycle b = new Bicycle();
        b.changeGear(2);
        b.speedUp(3);
        b.applyBrakes(1);

        System.out.println("Bicycle present state :");
        b.printStates();

        Car c = new Car();
        c.changeGear(2);
        c.speedUp(3);
        c.applyBrakes(1);

        System.out.println("Car present state :");
        c.printStates();

    }
}