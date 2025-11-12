package Problem4;

public class Ellipse extends Shape {
    protected double majorAxis;  // a
    protected double minorAxis;  // b
    
    // Constructor
    public Ellipse(String name, double majorAxis, double minorAxis) {
        super(name);
        this.majorAxis = majorAxis;
        this.minorAxis = minorAxis;
    }
    
    // Getters
    public double getMajorAxis() {
        return majorAxis;
    }
    
    public double getMinorAxis() {
        return minorAxis;
    }
    
    // Setters
    public void setMajorAxis(double majorAxis) {
        this.majorAxis = majorAxis;
    }
    
    public void setMinorAxis(double minorAxis) {
        this.minorAxis = minorAxis;
    }
    
    // Override methods
    @Override
    public double getArea() {
        return Math.PI * majorAxis * minorAxis;
    }
    
    @Override
    public double getPerimeter() {
        // Changed variables to make the return neater.
        double maj = majorAxis;
        double min = minorAxis;
 
        if (maj == min) {
            return 2 * Math.PI * maj;
        }

        return 2 * Math.PI * Math.sqrt(maj * maj + min * min - ((maj - min) * (maj - min)) / 2.0);
    }
    
    // Scalable interface
    @Override
    public void scale(double scaleFactor) {
        this.majorAxis *= scaleFactor;
        this.minorAxis *= scaleFactor;
    }
}
