package co.unicauca.practice.polymorphism.domain;

/**
 *
 * @author Santiago Solarte
 */
public abstract class Figure {
    protected double x;
    protected double y;

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
    
    public abstract double calculateArea();
    public abstract double calculatePerimeter();
}
