package Problem3;

public class ShapesDemo {
    public static void main(String[] args) {
        // Create an array of Shape objects (demonstrating polymorphism)
        Shape[] shapes = {
            new Circle("Circle", 5.0),
            new Ellipse("Ellipse", 7.0, 4.0),
            new Triangle("Triangle", 3.0, 4.0, 5.0),
            new EquilateralTriangle("Equilateral Triangle", 6.0)
        };
        
        System.out.println("Shape Information");
        System.out.println(); // blank line for readability
        
        // Loop through the array and print each shape's information
        // Using polymorphism - the correct toString() method is called for each shape
        for (Shape shape : shapes) {
            System.out.println(shape.toString());
        }
        
        System.out.println(); // blank line for readability
        System.out.println("Individual Shape Details");
        System.out.println(); // blank line for readability
        
        // Alternative loop showing explicit method calls
        for (int i = 0; i < shapes.length; i++) {
            Shape shape = shapes[i];
            System.out.println("Shape " + (i + 1) + ":");
            System.out.println("  Name: " + shape.getName());
            System.out.println("  Area: " + String.format("%.2f", shape.getArea()));
            System.out.println("  Perimeter: " + String.format("%.2f", shape.getPerimeter()));
            System.out.println(); // blank line for readability
        }
    }
}
