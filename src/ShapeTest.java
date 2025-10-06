// Abstract class
abstract class Shape {
    // Abstract methods (no body)
    public abstract double area();
    public abstract double perimeter();

    // Concrete method (can be inherited)
    public void display() {
        System.out.println("This is a shape.");
    }
}

// Circle class
class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    // Implement abstract methods
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }
}

// Rectangle class
class Rectangle extends Shape {
    private double length, width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Implement abstract methods
    @Override
    public double area() {
        return length * width;
    }

    @Override
    public double perimeter() {
        return 2 * (length + width);
    }
}

// Main class to test
public class ShapeTest {
    public static void main(String[] args) {
        Shape circle = new Circle(5); // polymorphism
        Shape rectangle = new Rectangle(4, 6);

        circle.display();
        System.out.println("Circle Area: " + circle.area());
        System.out.println("Circle Perimeter: " + circle.perimeter());

        rectangle.display();
        System.out.println("Rectangle Area: " + rectangle.area());
        System.out.println("Rectangle Perimeter: " + rectangle.perimeter());
    }
}
