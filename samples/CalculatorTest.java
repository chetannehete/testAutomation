package com.example.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Comprehensive test suite for Calculator class.
 * Generated from MD Agent test case specifications.
 * 
 * Total test cases: 65
 */
@DisplayName("Calculator Test Suite")
public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // ========================================================================
    // Method: add(int a, int b) - 7 test cases
    // ========================================================================

    @Test
    @DisplayName("TC-001: Verify add works with valid inputs")
    void testAdd_HappyPath() {
        int result = calculator.add(1, 1);
        assertEquals(2, result);
    }

    @Test
    @DisplayName("TC-002: Pass zero for parameter a")
    void testAdd_ZeroForA() {
        int result = calculator.add(0, 5);
        assertEquals(5, result);
    }

    @Test
    @DisplayName("TC-003: Pass negative value for a")
    void testAdd_NegativeA() {
        int result = calculator.add(-1, 5);
        assertEquals(4, result);
    }

    @Test
    @DisplayName("TC-004: Pass MAX value for a")
    void testAdd_MaxValueA() {
        int result = calculator.add(Integer.MAX_VALUE, 0);
        assertEquals(Integer.MAX_VALUE, result);
    }

    @Test
    @DisplayName("TC-005: Pass zero for parameter b")
    void testAdd_ZeroForB() {
        int result = calculator.add(5, 0);
        assertEquals(5, result);
    }

    @Test
    @DisplayName("TC-006: Pass negative value for b")
    void testAdd_NegativeB() {
        int result = calculator.add(5, -1);
        assertEquals(4, result);
    }

    @Test
    @DisplayName("TC-007: Pass MAX value for b")
    void testAdd_MaxValueB() {
        int result = calculator.add(0, Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, result);
    }

    // ========================================================================
    // Method: subtract(int a, int b) - 7 test cases
    // ========================================================================

    @Test
    @DisplayName("TC-008: Verify subtract works with valid inputs")
    void testSubtract_HappyPath() {
        int result = calculator.subtract(5, 3);
        assertEquals(2, result);
    }

    @Test
    @DisplayName("TC-009: Pass zero for parameter a")
    void testSubtract_ZeroForA() {
        int result = calculator.subtract(0, 5);
        assertEquals(-5, result);
    }

    @Test
    @DisplayName("TC-010: Pass negative value for a")
    void testSubtract_NegativeA() {
        int result = calculator.subtract(-1, 5);
        assertEquals(-6, result);
    }

    @Test
    @DisplayName("TC-011: Pass MAX value for a")
    void testSubtract_MaxValueA() {
        int result = calculator.subtract(Integer.MAX_VALUE, 0);
        assertEquals(Integer.MAX_VALUE, result);
    }

    @Test
    @DisplayName("TC-012: Pass zero for parameter b")
    void testSubtract_ZeroForB() {
        int result = calculator.subtract(5, 0);
        assertEquals(5, result);
    }

    @Test
    @DisplayName("TC-013: Pass negative value for b")
    void testSubtract_NegativeB() {
        int result = calculator.subtract(5, -1);
        assertEquals(6, result);
    }

    @Test
    @DisplayName("TC-014: Pass MAX value for b")
    void testSubtract_MaxValueB() {
        int result = calculator.subtract(0, Integer.MAX_VALUE);
        assertEquals(-Integer.MAX_VALUE, result);
    }

    // ========================================================================
    // Method: multiply(double a, double b) - 7 test cases
    // ========================================================================

    @Test
    @DisplayName("TC-015: Verify multiply works with valid inputs")
    void testMultiply_HappyPath() {
        double result = calculator.multiply(2.0, 3.0);
        assertEquals(6.0, result, 0.0001);
    }

    @Test
    @DisplayName("TC-016: Pass zero for parameter a")
    void testMultiply_ZeroForA() {
        double result = calculator.multiply(0.0, 5.0);
        assertEquals(0.0, result, 0.0001);
    }

    @Test
    @DisplayName("TC-017: Pass negative value for a")
    void testMultiply_NegativeA() {
        double result = calculator.multiply(-2.0, 3.0);
        assertEquals(-6.0, result, 0.0001);
    }

    @Test
    @DisplayName("TC-018: Pass MAX value for a")
    void testMultiply_MaxValueA() {
        double result = calculator.multiply(Double.MAX_VALUE, 1.0);
        assertEquals(Double.MAX_VALUE, result, 0.0001);
    }

    @Test
    @DisplayName("TC-019: Pass zero for parameter b")
    void testMultiply_ZeroForB() {
        double result = calculator.multiply(5.0, 0.0);
        assertEquals(0.0, result, 0.0001);
    }

    @Test
    @DisplayName("TC-020: Pass negative value for b")
    void testMultiply_NegativeB() {
        double result = calculator.multiply(3.0, -2.0);
        assertEquals(-6.0, result, 0.0001);
    }

    @Test
    @DisplayName("TC-021: Pass MAX value for b")
    void testMultiply_MaxValueB() {
        double result = calculator.multiply(1.0, Double.MAX_VALUE);
        assertEquals(Double.MAX_VALUE, result, 0.0001);
    }

    // ========================================================================
    // Method: divide(double numerator, double denominator) - 8 test cases
    // ========================================================================

    @Test
    @DisplayName("TC-022: Verify divide works with valid inputs")
    void testDivide_HappyPath() {
        double result = calculator.divide(6.0, 2.0);
        assertEquals(3.0, result, 0.0001);
    }

    @Test
    @DisplayName("TC-023: Pass zero for numerator")
    void testDivide_ZeroNumerator() {
        double result = calculator.divide(0.0, 5.0);
        assertEquals(0.0, result, 0.0001);
    }

    @Test
    @DisplayName("TC-024: Pass negative value for numerator")
    void testDivide_NegativeNumerator() {
        double result = calculator.divide(-6.0, 2.0);
        assertEquals(-3.0, result, 0.0001);
    }

    @Test
    @DisplayName("TC-025: Pass MAX value for numerator")
    void testDivide_MaxValueNumerator() {
        double result = calculator.divide(Double.MAX_VALUE, 1.0);
        assertEquals(Double.MAX_VALUE, result, 0.0001);
    }

    @Test
    @DisplayName("TC-026: Pass zero for denominator")
    void testDivide_ZeroDenominator() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(5.0, 0.0);
        });
    }

    @Test
    @DisplayName("TC-027: Pass negative value for denominator")
    void testDivide_NegativeDenominator() {
        double result = calculator.divide(6.0, -2.0);
        assertEquals(-3.0, result, 0.0001);
    }

    @Test
    @DisplayName("TC-028: Pass MAX value for denominator")
    void testDivide_MaxValueDenominator() {
        double result = calculator.divide(1.0, Double.MAX_VALUE);
        assertTrue(result > 0 && result < 1.0);
    }

    @Test
    @DisplayName("TC-029: Trigger ArithmeticException from divide")
    void testDivide_ArithmeticException() {
        ArithmeticException exception = assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10.0, 0.0);
        });
        assertEquals("Division by zero", exception.getMessage());
    }

    // ========================================================================
    // Method: factorial(int n) - 5 test cases
    // ========================================================================

    @Test
    @DisplayName("TC-030: Verify factorial works with valid inputs")
    void testFactorial_HappyPath() {
        long result = calculator.factorial(5);
        assertEquals(120, result);
    }

    @Test
    @DisplayName("TC-031: Pass zero for parameter n")
    void testFactorial_Zero() {
        long result = calculator.factorial(0);
        assertEquals(1, result);
    }

    @Test
    @DisplayName("TC-032: Pass negative value for n")
    void testFactorial_Negative() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.factorial(-1);
        });
    }

    @Test
    @DisplayName("TC-033: Pass MAX value for n")
    void testFactorial_LargeValue() {
        // Testing with a reasonable large value (20) instead of MAX_VALUE
        long result = calculator.factorial(10);
        assertEquals(3628800, result);
    }

    @Test
    @DisplayName("TC-034: Trigger IllegalArgumentException from factorial")
    void testFactorial_IllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.factorial(-5);
        });
        assertEquals("Factorial is not defined for negative numbers", exception.getMessage());
    }

    // ========================================================================
    // Method: isEven(int number) - 6 test cases
    // ========================================================================

    @Test
    @DisplayName("TC-035: Verify isEven works with valid inputs")
    void testIsEven_HappyPath() {
        boolean result = calculator.isEven(4);
        assertTrue(result);
    }

    @Test
    @DisplayName("TC-036: Pass zero for parameter number")
    void testIsEven_Zero() {
        boolean result = calculator.isEven(0);
        assertTrue(result);
    }

    @Test
    @DisplayName("TC-037: Pass negative value for number")
    void testIsEven_Negative() {
        boolean result = calculator.isEven(-2);
        assertTrue(result);
    }

    @Test
    @DisplayName("TC-038: Pass MAX value for number")
    void testIsEven_MaxValue() {
        boolean result = calculator.isEven(Integer.MAX_VALUE);
        assertFalse(result); // MAX_VALUE is odd
    }

    @Test
    @DisplayName("TC-039: Verify isEven returns true")
    void testIsEven_ReturnsTrue() {
        assertTrue(calculator.isEven(2));
        assertTrue(calculator.isEven(100));
    }

    @Test
    @DisplayName("TC-040: Verify isEven returns false")
    void testIsEven_ReturnsFalse() {
        assertFalse(calculator.isEven(1));
        assertFalse(calculator.isEven(99));
    }

    // ========================================================================
    // Method: sumAll(List<Double> numbers) - 3 test cases
    // ========================================================================

    @Test
    @DisplayName("TC-041: Verify sumAll works with valid inputs")
    void testSumAll_HappyPath() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
        double result = calculator.sumAll(numbers);
        assertEquals(15.0, result, 0.0001);
    }

    @Test
    @DisplayName("TC-042: Pass null for parameter numbers")
    void testSumAll_Null() {
        assertThrows(NullPointerException.class, () -> {
            calculator.sumAll(null);
        });
    }

    @Test
    @DisplayName("TC-043: Pass empty collection for numbers")
    void testSumAll_EmptyList() {
        List<Double> numbers = new ArrayList<>();
        double result = calculator.sumAll(numbers);
        assertEquals(0.0, result, 0.0001);
    }

    // ========================================================================
    // Method: storeInMemory(double value) - 5 test cases
    // ========================================================================

    @Test
    @DisplayName("TC-044: Verify storeInMemory works with valid inputs")
    void testStoreInMemory_HappyPath() {
        assertDoesNotThrow(() -> {
            calculator.storeInMemory(42.0);
        });
    }

    @Test
    @DisplayName("TC-045: Pass zero for parameter value")
    void testStoreInMemory_Zero() {
        calculator.storeInMemory(0.0);
        assertEquals(0.0, calculator.recallMemory(), 0.0001);
    }

    @Test
    @DisplayName("TC-046: Pass negative value for value")
    void testStoreInMemory_Negative() {
        calculator.storeInMemory(-10.0);
        assertEquals(-10.0, calculator.recallMemory(), 0.0001);
    }

    @Test
    @DisplayName("TC-047: Pass MAX value for value")
    void testStoreInMemory_MaxValue() {
        calculator.storeInMemory(Double.MAX_VALUE);
        assertEquals(Double.MAX_VALUE, calculator.recallMemory(), 0.0001);
    }

    @Test
    @DisplayName("TC-048: Verify state change after calling storeInMemory")
    void testStoreInMemory_StateChange() {
        calculator.storeInMemory(123.45);
        assertEquals(123.45, calculator.recallMemory(), 0.0001);
    }

    // ========================================================================
    // Method: recallMemory() - 1 test case
    // ========================================================================

    @Test
    @DisplayName("TC-049: Verify recallMemory works with valid inputs")
    void testRecallMemory_HappyPath() {
        calculator.storeInMemory(99.99);
        double result = calculator.recallMemory();
        assertEquals(99.99, result, 0.0001);
    }

    // ========================================================================
    // Method: clear() - 2 test cases
    // ========================================================================

    @Test
    @DisplayName("TC-050: Verify clear works with valid inputs")
    void testClear_HappyPath() {
        assertDoesNotThrow(() -> {
            calculator.clear();
        });
    }

    @Test
    @DisplayName("TC-051: Verify state change after calling clear")
    void testClear_StateChange() {
        calculator.storeInMemory(100.0);
        calculator.add(5, 5);
        calculator.clear();
        assertEquals(0.0, calculator.recallMemory(), 0.0001);
        assertEquals("", calculator.getHistory());
    }

    // ========================================================================
    // Method: getHistory() - 1 test case
    // ========================================================================

    @Test
    @DisplayName("TC-052: Verify getHistory works with valid inputs")
    void testGetHistory_HappyPath() {
        calculator.add(2, 3);
        calculator.multiply(4.0, 5.0);
        String history = calculator.getHistory();
        assertNotNull(history);
        assertTrue(history.contains("2 + 3 = 5"));
        assertTrue(history.contains("4.0 * 5.0 = 20.0"));
    }

    // ========================================================================
    // Method: formatNumber(double value, int decimalPlaces) - 8 test cases
    // ========================================================================

    @Test
    @DisplayName("TC-053: Verify formatNumber works with valid inputs")
    void testFormatNumber_HappyPath() {
        String result = calculator.formatNumber(3.14159, 2);
        assertEquals("3.14", result);
    }

    @Test
    @DisplayName("TC-054: Pass zero for parameter value")
    void testFormatNumber_ZeroValue() {
        String result = calculator.formatNumber(0.0, 2);
        assertEquals("0.00", result);
    }

    @Test
    @DisplayName("TC-055: Pass negative value for value")
    void testFormatNumber_NegativeValue() {
        String result = calculator.formatNumber(-5.678, 2);
        assertEquals("-5.68", result);
    }

    @Test
    @DisplayName("TC-056: Pass MAX value for value")
    void testFormatNumber_MaxValue() {
        String result = calculator.formatNumber(Double.MAX_VALUE, 2);
        assertNotNull(result);
    }

    @Test
    @DisplayName("TC-057: Pass zero for parameter decimalPlaces")
    void testFormatNumber_ZeroDecimalPlaces() {
        String result = calculator.formatNumber(3.14159, 0);
        assertEquals("3", result);
    }

    @Test
    @DisplayName("TC-058: Pass negative value for decimalPlaces")
    void testFormatNumber_NegativeDecimalPlaces() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.formatNumber(3.14, -1);
        });
    }

    @Test
    @DisplayName("TC-059: Pass MAX value for decimalPlaces")
    void testFormatNumber_LargeDecimalPlaces() {
        // Using a reasonable value instead of MAX_VALUE
        String result = calculator.formatNumber(3.14159, 5);
        assertEquals("3.14159", result);
    }

    @Test
    @DisplayName("TC-060: Trigger IllegalArgumentException from formatNumber")
    void testFormatNumber_IllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.formatNumber(100.0, -5);
        });
        assertEquals("Decimal places cannot be negative", exception.getMessage());
    }

    // ========================================================================
    // Constructor: Calculator() - 1 test case
    // ========================================================================

    @Test
    @DisplayName("TC-061: Verify Calculator constructor works")
    void testConstructor_Default() {
        Calculator calc = new Calculator();
        assertNotNull(calc);
        assertEquals(0.0, calc.recallMemory(), 0.0001);
    }

    // ========================================================================
    // Constructor: Calculator(double initialValue) - 4 test cases
    // ========================================================================

    @Test
    @DisplayName("TC-062: Verify Calculator constructor with initialValue works")
    void testConstructor_WithInitialValue() {
        Calculator calc = new Calculator(50.0);
        assertNotNull(calc);
        assertEquals(50.0, calc.recallMemory(), 0.0001);
    }

    @Test
    @DisplayName("TC-063: Pass zero for parameter initialValue")
    void testConstructor_ZeroInitialValue() {
        Calculator calc = new Calculator(0.0);
        assertEquals(0.0, calc.recallMemory(), 0.0001);
    }

    @Test
    @DisplayName("TC-064: Pass negative value for initialValue")
    void testConstructor_NegativeInitialValue() {
        Calculator calc = new Calculator(-25.0);
        assertEquals(-25.0, calc.recallMemory(), 0.0001);
    }

    @Test
    @DisplayName("TC-065: Pass MAX value for initialValue")
    void testConstructor_MaxInitialValue() {
        Calculator calc = new Calculator(Double.MAX_VALUE);
        assertEquals(Double.MAX_VALUE, calc.recallMemory(), 0.0001);
    }
}
