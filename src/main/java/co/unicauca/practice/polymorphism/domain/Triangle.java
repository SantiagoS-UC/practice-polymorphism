package co.unicauca.practice.polymorphism.domain;

/**
 *
 * @author Santiago Solarte
 */
public class Triangle extends Figure {
    public Triangle(double base, double height) {
        this.x = base;
        this.y = height;
    }

    @Override
    public double calculateArea() {
        return (x*y)/2;
    }

    @Override
    public double calculatePerimeter() {
        double h = Math.sqrt(x * x + y * y);
        
        return x + y + h; 
    }
}
