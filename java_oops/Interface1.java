package java_oops;

interface Shape {
    double DEFAULT_VALUE = 1.0;   // public static final constant

    double calculateArea();
    double calculatePerimeter();

    default String getDescription() {
        return "A Shape with unspecified dimensions";
    }
}

// Abstract Circle
abstract class Circle implements Shape {
    protected double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle() {
        this.radius = DEFAULT_VALUE;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String getDescription() {
        return "A circle with radius " + radius;
    }
}

// Concrete class for Circle
class CircleImpl extends Circle {

    public CircleImpl(double radius) {
        super(radius);
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// Abstract Rectangle
abstract class Rectangle implements Shape {
    protected double length;
    protected double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public Rectangle() {
        this.length = DEFAULT_VALUE;
        this.width = DEFAULT_VALUE;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }

    @Override
    public String getDescription() {
        return "A Rectangle with length " + length + " and width " + width;
    }
}

// Concrete class for Rectangle
class RectangleImpl extends Rectangle {

    public RectangleImpl(double length, double width) {
        super(length, width);
    }
}

public class Interface1 {

    public static void main(String[] args) {

        CircleImpl c1 = new CircleImpl(5);
        System.out.println(c1.getDescription());
        System.out.println("Area: " + c1.calculateArea());
        System.out.println("Perimeter: " + c1.calculatePerimeter());

        RectangleImpl r1 = new RectangleImpl(4, 6);
        System.out.println(r1.getDescription());
        System.out.println("Area: " + r1.calculateArea());
        System.out.println("Perimeter: " + r1.calculatePerimeter());
    }
}