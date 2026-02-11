package co.unicauca.practice.polymorphism.domain;

/**
 *
 * @author Santiago Solarte
 */
public class Square extends Figure {
    public Square(double side) {
        this.x = side;
    }

    @Override
    public double calculateArea() {
        return x*x;
    }

    @Override
    public double calculatePerimeter() {
        return 4*x;
    }
}
