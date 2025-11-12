package Problem4;

public class Circle extends Ellipse {
    
    // Constructor
    public Circle(String name, double radius) {
        super(name, radius, radius);  // Circle has equal major and minor axes
    }
    
    // Getters
    public double getRadius() {
        return majorAxis;
    }
    
    // Setters
    public void setRadius(double radius) {
        this.majorAxis = radius;
        this.minorAxis = radius;
    }
    
    // Override methods
    @Override
    public double getArea() {
        return Math.PI * majorAxis * majorAxis;
    }
    
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * majorAxis;
    }
    
    // Override scale method for Circle
    @Override
    public void scale(double scaleFactor) {
        // Scale the radius (both majorAxis and minorAxis are the same)
        this.majorAxis *= scaleFactor;
        this.minorAxis *= scaleFactor;
    }
}
