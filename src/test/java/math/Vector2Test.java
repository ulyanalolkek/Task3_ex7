package math;

import kozhukhova.math.AbstractVector;
import kozhukhova.math.Vector;
import kozhukhova.math.Vector2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Vector2Test {
    private static final double EPS = 1e-9;
    private final Vector<Vector2> a = new Vector2(3, 4);
    private final Vector<Vector2> b = new Vector2(-1, 2);

    private void assertVector(double[] expected, Vector<Vector2> actual) {
        assertArrayEquals(expected, actual.toArray(), EPS);
    }

    @Test
    void constructorAndGetters() {
        Vector2 vector = new Vector2(3, 4);
        assertEquals(2, vector.size());
        assertEquals(3, vector.getX(), EPS);
        assertEquals(4, vector.getY(), EPS);
        assertVector(new double[]{0, 0}, new Vector2());
        assertThrows(IndexOutOfBoundsException.class, () -> vector.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> vector.get(2));
    }

    @Test
    void addition() {
        assertVector(new double[]{2, 6}, a.add(b));
    }

    @Test
    void subtraction() {
        assertVector(new double[]{4, 2}, a.subtract(b));
        assertVector(new double[]{0, 0}, a.subtract(a));
    }

    @Test
    void multiplicationByScalar() {
        assertVector(new double[]{-6, -8}, a.multiply(-2));
        assertVector(new double[]{0, 0}, a.multiply(0));
    }

    @Test
    void divisionByScalar() {
        assertVector(new double[]{1.5, 2.0}, a.divide(2));
        assertVector(new double[]{-3, -4}, a.divide(-1));
    }

    @Test
    void divisionByZero() {
        assertThrows(ArithmeticException.class, () -> a.divide(0.0));
        assertThrows(ArithmeticException.class, () -> a.divide(-0.0));
    }

    @Test
    void length() {
        assertEquals(5, a.length(), EPS);
        assertEquals(0, new Vector2().length(), EPS);
    }

    @Test
    void normalization() {
        Vector2 normalized = a.normalize();
        assertVector(new double[]{3.0 / 5, 4.0 / 5}, normalized);
        assertEquals(1.0, normalized.length(), EPS);
    }

    @Test
    void normalizationOfZeroVector() {
        assertThrows(ArithmeticException.class, () -> new Vector2().normalize());
    }

    @Test
    void normalizationOfVerySmallAndLargeVectors() {
        assertEquals(1.0, new Vector2(1e-300, 1e-300).normalize().length(), EPS);
        assertEquals(1.0, new Vector2(Double.MAX_VALUE, Double.MAX_VALUE).normalize().length(), EPS);
        assertThrows(ArithmeticException.class, () -> new Vector2(Double.NaN, 0).normalize());
    }

    @Test
    void dotProduct() {
        assertEquals(5, a.dot(b), EPS);
        assertEquals(25, a.dot(a), EPS);
        assertEquals(0, a.dot(new Vector2()), EPS);
    }

    @Test
    void operationsDoNotChangeOriginalVector() {
        a.add(b);
        a.subtract(b);
        a.multiply(5);
        a.divide(2);
        a.normalize();
        double[] copy = a.toArray();
        copy[0] = 100;
        assertVector(new double[]{3, 4}, a);
        assertVector(new double[]{-1, 2}, b);
    }

    @Test
    void nullArgumentIsRejected() {
        assertThrows(NullPointerException.class, () -> a.add(null));
        assertThrows(NullPointerException.class, () -> a.subtract(null));
        assertThrows(NullPointerException.class, () -> a.dot(null));
    }

    @Test
    void incorrectSizeViaInterface() {
        Vector<Vector2> wrong = new AbstractVector<Vector2>(1, 2, 3) {
            @Override
            protected Vector2 create(double[] values) {
                return new Vector2(values[0], values[1]);
            }
        };
        assertThrows(IllegalArgumentException.class, () -> a.add(wrong));
        assertThrows(IllegalArgumentException.class, () -> a.subtract(wrong));
        assertThrows(IllegalArgumentException.class, () -> a.dot(wrong));
    }
}
