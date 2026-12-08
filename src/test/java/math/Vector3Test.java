package math;

import kozhukhova.math.Vector;
import kozhukhova.math.Vector3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Vector3Test {
    private static final double EPS = 1e-9;
    private final Vector<Vector3> a = new Vector3(2, 3, 6);
    private final Vector<Vector3> b = new Vector3(-1, 4, 2);

    private void assertVector(double[] expected, Vector<Vector3> actual) {
        assertArrayEquals(expected, actual.toArray(), EPS);
    }

    @Test
    void constructorAndGetters() {
        Vector3 vector = new Vector3(2, 3, 6);
        assertEquals(3, vector.size());
        assertEquals(2, vector.getX(), EPS);
        assertEquals(3, vector.getY(), EPS);
        assertEquals(6, vector.getZ(), EPS);
        assertVector(new double[]{0, 0, 0}, new Vector3());
        assertThrows(IndexOutOfBoundsException.class, () -> vector.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> vector.get(3));
    }

    @Test
    void addition() {
        assertVector(new double[]{1, 7, 8}, a.add(b));
    }

    @Test
    void subtraction() {
        assertVector(new double[]{3, -1, 4}, a.subtract(b));
        assertVector(new double[]{0, 0, 0}, a.subtract(a));
    }

    @Test
    void multiplicationByScalar() {
        assertVector(new double[]{-4, -6, -12}, a.multiply(-2));
        assertVector(new double[]{0, 0, 0}, a.multiply(0));
    }

    @Test
    void divisionByScalar() {
        assertVector(new double[]{1.0, 1.5, 3.0}, a.divide(2));
        assertVector(new double[]{-2, -3, -6}, a.divide(-1));
    }

    @Test
    void divisionByZero() {
        assertThrows(ArithmeticException.class, () -> a.divide(0.0));
        assertThrows(ArithmeticException.class, () -> a.divide(-0.0));
    }

    @Test
    void length() {
        assertEquals(7, a.length(), EPS);
        assertEquals(0, new Vector3().length(), EPS);
    }

    @Test
    void normalization() {
        Vector3 normalized = a.normalize();
        assertVector(new double[]{2.0 / 7, 3.0 / 7, 6.0 / 7}, normalized);
        assertEquals(1.0, normalized.length(), EPS);
    }

    @Test
    void normalizationOfZeroVector() {
        assertThrows(ArithmeticException.class, () -> new Vector3().normalize());
    }

    @Test
    void normalizationOfVerySmallAndLargeVectors() {
        assertEquals(1.0, new Vector3(1e-300, 1e-300, 1e-300).normalize().length(), EPS);
        assertEquals(1.0, new Vector3(Double.MAX_VALUE, Double.MAX_VALUE, Double.MAX_VALUE).normalize().length(), EPS);
        assertThrows(ArithmeticException.class, () -> new Vector3(Double.NaN, 0, 0).normalize());
    }

    @Test
    void dotProduct() {
        assertEquals(22, a.dot(b), EPS);
        assertEquals(49, a.dot(a), EPS);
        assertEquals(0, a.dot(new Vector3()), EPS);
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
        assertVector(new double[]{2, 3, 6}, a);
        assertVector(new double[]{-1, 4, 2}, b);
    }

    @Test
    void nullArgumentIsRejected() {
        assertThrows(NullPointerException.class, () -> a.add(null));
        assertThrows(NullPointerException.class, () -> a.subtract(null));
        assertThrows(NullPointerException.class, () -> a.dot(null));
    }

    @Test
    void crossProduct() {
        Vector3 x = new Vector3(1, 0, 0);
        Vector3 y = new Vector3(0, 1, 0);
        assertVector(new double[]{0, 0, 1}, x.cross(y));
        assertVector(new double[]{0, 0, -1}, y.cross(x));
        assertVector(new double[]{0, 0, 0}, x.cross(x));
        Vector3 result = new Vector3(2, 3, 6).cross(b);
        assertVector(new double[]{-18, -10, 11}, result);
        assertEquals(0, result.dot(a), EPS);
        assertEquals(0, result.dot(b), EPS);
        assertThrows(NullPointerException.class, () -> x.cross(null));
    }
}
