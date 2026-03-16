class Vehicle {

    // final method
    final void displaySpeed() {
        System.out.println("Maximum speed is 120 km/h");
    }
}

class Car extends Vehicle {

    // This method cannot override displaySpeed()
    void show() {
        System.out.println("This is a car");
    }
}

public class FinalMethodExample {
    public static void main(String[] args) {
        Car c = new Car();
        c.displaySpeed();
        c.show();
    }
}
