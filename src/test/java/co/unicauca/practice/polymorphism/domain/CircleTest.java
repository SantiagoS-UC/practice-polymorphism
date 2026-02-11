package co.unicauca.practice.polymorphism.domain;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Santiago Solarte
 */
public class CircleTest {
    
    public CircleTest() {
    }

    @Test
    public void testCalculateArea() {
        System.out.println("Calculate Area");
        Circle circle = new Circle(1);
        double expResult = 3.1415;
        double result = circle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }

    @Test
    public void testCalculatePerimeter() {
        System.out.println("Calculate Perimeter");
        Circle circle = new Circle(1);
        double expResult = Math.PI*2;
        double result = circle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
}
