package co.unicauca.practice.polymorphism;

import co.unicauca.practice.polymorphism.domain.Figure;
import co.unicauca.practice.polymorphism.domain.Circle;
import co.unicauca.practice.polymorphism.domain.Square;
import co.unicauca.practice.polymorphism.domain.Triangle;

/**
 *
 * @author Santiago Solarte
 */
public class Main {

    public static void main(String[] args) {
        Figure circule = new Circle(5);
        Figure square = new Square(5);
        Figure triangle = new Triangle(5,5);
        
        // Circle
        System.out.println("The area of the circle is: " + circule.calculateArea());
        System.out.println("The perimeter of the circle is: " + circule.calculatePerimeter());
        
        // Square
        System.out.println("The area of the square is: " + square.calculateArea());
        System.out.println("The perimeter of the square is: " + square.calculatePerimeter());
        
        // Triangle
        System.out.println("The area of the triangle is: " + triangle.calculateArea());
        System.out.println("The perimeter of the triangle is: " + triangle.calculatePerimeter());
    }
}
