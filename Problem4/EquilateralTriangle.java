package Problem4;

public class EquilateralTriangle extends Triangle {
    
    // Constructor
    public EquilateralTriangle(String name, double sideLength) {
        super(name, sideLength, sideLength, sideLength);
    }
    
    // Getters
    public double getSideLength() {
        return sideA;  // All sides are equal, so return any one
    }
    
    // Setters
    public void setSideLength(double sideLength) {
        this.sideA = sideLength;
        this.sideB = sideLength;
        this.sideC = sideLength;
    }
    
    // Override methods
    @Override
    public double getPerimeter() {
        return 3 * sideA;
    }
    
    @Override
    public double getArea() {
        return (Math.sqrt(3) / 4) * sideA * sideA;
    }
    
    // Override scale method for EquilateralTriangle
    @Override
    public void scale(double scaleFactor) {
        // Scale all sides equally (they're all the same anyway)
        this.sideA *= scaleFactor;
        this.sideB *= scaleFactor;
        this.sideC *= scaleFactor;
    }
}
