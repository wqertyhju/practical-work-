package ru.edu.pr11;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BonusCalculatorTest {
    @Test
    public void testNegativeSales() {
        BonusCalculator calc = new BonusCalculator();
        assertThrows(IllegalArgumentException.class, () -> calc.calculate(-100));
    }

    @Test
    public void testBoundary() {
        BonusCalculator calc = new BonusCalculator();
        assertEquals(15000.0, calc.calculate(100000), 0.01);
    }

    @Test
    public void testBelowThreshold() {
        BonusCalculator calc = new BonusCalculator();
        assertEquals(2500.0, calc.calculate(50000), 0.01);
    }

    @Test
    public void testCheckThreshold() {
        BonusCalculator calc = new BonusCalculator();
        assertTrue(calc.checkThreshold(19));
        assertFalse(calc.checkThreshold(18));
    }
}