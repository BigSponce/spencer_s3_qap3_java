package Problem4;

public class Triangle extends Shape {
    protected double sideA;
    protected double sideB;
    protected double sideC;
    
    // Constructor
    public Triangle(String name, double sideA, double sideB, double sideC) {
        super(name);
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }
    
    // Getters
    public double getSideA() {
        return sideA;
    }
    
    public double getSideB() {
        return sideB;
    }
    
    public double getSideC() {
        return sideC;
    }
    
    // Setters
    public void setSideA(double sideA) {
        this.sideA = sideA;
    }
    
    public void setSideB(double sideB) {
        this.sideB = sideB;
    }
    
    public void setSideC(double sideC) {
        this.sideC = sideC;
    }
    
    // Override methods
    @Override
    public double getPerimeter() {
        return sideA + sideB + sideC;
    }
    
    @Override
    public double getArea() {
        double s = getPerimeter() / 2.0;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }
    
    // Scalable interface
    @Override
    public void scale(double scaleFactor) {
        this.sideA *= scaleFactor;
        this.sideB *= scaleFactor;
        this.sideC *= scaleFactor;
    }
}
