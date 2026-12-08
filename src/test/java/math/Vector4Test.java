package math;

import kozhukhova.math.Vector;
import kozhukhova.math.Vector4;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Vector4Test {
    private static final double EPS = 1e-9;
    private final Vector<Vector4> a = new Vector4(1, 2, 2, 4);
    private final Vector<Vector4> b = new Vector4(3, -1, 0, 2);

    private void assertVector(double[] expected, Vector<Vector4> actual) {
        assertArrayEquals(expected, actual.toArray(), EPS);
    }

    @Test
    void constructorAndGetters() {
        Vector4 vector = new Vector4(1, 2, 2, 4);
        assertEquals(4, vector.size());
        assertEquals(1, vector.getX(), EPS);
        assertEquals(2, vector.getY(), EPS);
        assertEquals(2, vector.getZ(), EPS);
        assertEquals(4, vector.getW(), EPS);
        assertVector(new double[]{0, 0, 0, 0}, new Vector4());
        assertThrows(IndexOutOfBoundsException.class, () -> vector.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> vector.get(4));
    }

    @Test
    void addition() {
        assertVector(new double[]{4, 1, 2, 6}, a.add(b));
    }

    @Test
    void subtraction() {
        assertVector(new double[]{-2, 3, 2, 2}, a.subtract(b));
        assertVector(new double[]{0, 0, 0, 0}, a.subtract(a));
    }

    @Test
    void multiplicationByScalar() {
        assertVector(new double[]{-2, -4, -4, -8}, a.multiply(-2));
        assertVector(new double[]{0, 0, 0, 0}, a.multiply(0));
    }

    @Test
    void divisionByScalar() {
        assertVector(new double[]{0.5, 1.0, 1.0, 2.0}, a.divide(2));
        assertVector(new double[]{-1, -2, -2, -4}, a.divide(-1));
    }

    @Test
    void divisionByZero() {
        assertThrows(ArithmeticException.class, () -> a.divide(0.0));
        assertThrows(ArithmeticException.class, () -> a.divide(-0.0));
    }

    @Test
    void length() {
        assertEquals(5, a.length(), EPS);
        assertEquals(0, new Vector4().length(), EPS);
    }

    @Test
    void normalization() {
        Vector4 normalized = a.normalize();
        assertVector(new double[]{1.0 / 5, 2.0 / 5, 2.0 / 5, 4.0 / 5}, normalized);
        assertEquals(1.0, normalized.length(), EPS);
    }

    @Test
    void normalizationOfZeroVector() {
        assertThrows(ArithmeticException.class, () -> new Vector4().normalize());
    }

    @Test
    void normalizationOfVerySmallAndLargeVectors() {
        assertEquals(1.0, new Vector4(1e-300, 1e-300, 1e-300, 1e-300).normalize().length(), EPS);
        assertEquals(1.0, new Vector4(Double.MAX_VALUE, Double.MAX_VALUE, Double.MAX_VALUE, Double.MAX_VALUE).normalize().length(), EPS);
        assertThrows(ArithmeticException.class, () -> new Vector4(Double.NaN, 0, 0, 0).normalize());
    }

    @Test
    void dotProduct() {
        assertEquals(9, a.dot(b), EPS);
        assertEquals(25, a.dot(a), EPS);
        assertEquals(0, a.dot(new Vector4()), EPS);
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
        assertVector(new double[]{1, 2, 2, 4}, a);
        assertVector(new double[]{3, -1, 0, 2}, b);
    }

    @Test
    void nullArgumentIsRejected() {
        assertThrows(NullPointerException.class, () -> a.add(null));
        assertThrows(NullPointerException.class, () -> a.subtract(null));
        assertThrows(NullPointerException.class, () -> a.dot(null));
    }
}
