package co.unicauca.practice.polymorphism.domain;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Santiago Solarte
 */
public class SquareTest {
    
    public SquareTest() {
    }

    @Test
    public void testCalculateArea() {
        System.out.println("Calculate Area");
        Square square = new Square(1);
        double expResult = 1;
        double result = square.calculateArea();
        assertEquals(expResult, result, 0.01);
    }

    @Test
    public void testCalculatePerimeter() {
        System.out.println("Calculate Perimeter");
        Square square = new Square(1);
        double expResult = 4;
        double result = square.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
}
