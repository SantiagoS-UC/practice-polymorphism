package co.unicauca.practice.polymorphism.domain;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Santiago Solarte
 */
public class TriangleTest {
    
    public TriangleTest() {
    }

    @Test
    public void testCalculateArea() {
        System.out.println("Calculate Area");
        Triangle triangle = new Triangle(3, 4);
        double expResult = 6;
        double result = triangle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }

    @Test
    public void testCalculatePerimeter() {
        System.out.println("Calculate Perimeter");
        Triangle triangle = new Triangle(3, 4);
        double perimeter = triangle.calculatePerimeter();
        double expHypotenuse = 5;
        double expPerimeter = 3 + 4 + 5;
        assertEquals(expPerimeter, perimeter, 0.01);
    }
    
}
