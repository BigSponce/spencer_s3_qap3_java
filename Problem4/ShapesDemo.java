package Problem4;

public class ShapesDemo {
    
    // Static method to scale an array of Scalable objects
    public static void scaleShapes(Scalable[] scalableShapes, double scaleFactor) {
        System.out.println("Scaling all shapes by factor: " + scaleFactor);
        for (Scalable shape : scalableShapes) {
            shape.scale(scaleFactor);
        }
    }
    
    public static void main(String[] args) {
        // Create an array of Shape objects (demonstrating polymorphism)
        Shape[] shapes = {
            new Circle("Circle", 5.0),
            new Ellipse("Ellipse", 7.0, 4.0),
            new Triangle("Triangle", 3.0, 4.0, 5.0),
            new EquilateralTriangle("Equilateral Triangle", 6.0)
        };
        
        System.out.println("Before Scaling");
        System.out.println(); // blank line for readability
        
        // Loop through the array and print each shape's information
        for (Shape shape : shapes) {
            System.out.println(shape.toString());
        }
        
        System.out.println();
        
        // Scale all shapes by a custom factor (in this case 2.0)
        scaleShapes(shapes, 2.0);
        
        System.out.println();
        
        // Print shapes after scaling
        for (Shape shape : shapes) {
            System.out.println(shape.toString());
        }
        
        System.out.println();
        
        // Scale by a custom factor (in this case 0.5)
        scaleShapes(shapes, 0.5);
        
        System.out.println();
        
        // Print shapes after scaling
        for (Shape shape : shapes) {
            System.out.println(shape.toString());
        }
    }
}
