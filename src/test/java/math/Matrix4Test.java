package math;

import kozhukhova.math.Matrix;
import kozhukhova.math.Matrix4;
import kozhukhova.math.Vector;
import kozhukhova.math.Vector4;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Matrix4Test {
    private static final double EPS = 1e-9;
    private final Matrix<Matrix4, Vector4> a = new Matrix4(new double[][]{{0, 2, 1, 0}, {1, 1, 0, 1}, {2, 0, 1, 0}, {0, 1, 0, 2}});
    private final Matrix<Matrix4, Vector4> b = new Matrix4(new double[][]{{1, 0, 2, 1}, {0, 3, 1, 0}, {2, 1, 1, 0}, {0, 1, 2, 1}});

    private void assertMatrix(double[][] expected, Matrix<Matrix4, Vector4> actual) {
        assertEquals(expected.length, actual.size());
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], actual.toArray()[i], EPS);
        }
    }

    @Test
    void constructorAndGetters() {
        assertEquals(4, a.size());
        assertEquals(2, a.get(0, 1), EPS);
        assertMatrix(new double[][]{{0, 2, 1, 0}, {1, 1, 0, 1}, {2, 0, 1, 0}, {0, 1, 0, 2}}, a);
        assertThrows(IndexOutOfBoundsException.class, () -> a.get(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> a.get(0, 4));
    }

    @Test
    void zeroAndIdentity() {
        assertMatrix(new double[][]{{0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, new Matrix4());
        assertMatrix(new double[][]{{0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, Matrix4.zero());
        assertMatrix(new double[][]{{1, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}}, Matrix4.identity());
        assertMatrix(a.toArray(), a.multiply(Matrix4.identity()));
        assertMatrix(a.toArray(), Matrix4.identity().multiply(a));
        assertMatrix(new double[][]{{0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, a.multiply(Matrix4.zero()));
    }

    @Test
    void addition() {
        assertMatrix(new double[][]{{1, 2, 3, 1}, {1, 4, 1, 1}, {4, 1, 2, 0}, {0, 2, 2, 3}}, a.add(b));
    }

    @Test
    void subtraction() {
        assertMatrix(new double[][]{{-1, 2, -1, -1}, {1, -2, -1, 1}, {0, -1, 0, 0}, {0, 0, -2, 1}}, a.subtract(b));
        assertMatrix(new double[][]{{0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, a.subtract(a));
    }

    @Test
    void multiplicationByColumnVector() {
        assertArrayEquals(new double[]{-1, 3, 5, 6}, a.multiply(new Vector4(1, -2, 3, 4)).toArray(), EPS);
        assertArrayEquals(new double[]{0, 0, 0, 0}, a.multiply(new Vector4()).toArray(), EPS);
    }

    @Test
    void matrixMultiplication() {
        assertMatrix(new double[][]{{2, 7, 3, 0}, {1, 4, 5, 2}, {4, 1, 5, 2}, {0, 5, 5, 2}}, a.multiply(b));
        assertMatrix(new double[][]{{4, 3, 3, 2}, {5, 3, 1, 3}, {3, 5, 3, 1}, {5, 2, 2, 3}}, b.multiply(a));
    }

    @Test
    void transpose() {
        assertMatrix(new double[][]{{0, 1, 2, 0}, {2, 1, 0, 1}, {1, 0, 1, 0}, {0, 1, 0, 2}}, a.transpose());
        assertMatrix(a.toArray(), a.transpose().transpose());
    }

    @Test
    void determinant() {
        assertEquals(-6, a.determinant(), EPS);
        assertEquals(1, Matrix4.identity().determinant(), EPS);
        assertEquals(0, Matrix4.zero().determinant(), EPS);
    }

    @Test
    void inverse() {
        Matrix4 inverse = a.inverse();
        assertMatrix(new double[][]{{-0.16666666666666666, 0.6666666666666666, 0.16666666666666666, -0.3333333333333333}, {0.3333333333333333, 0.6666666666666666, -0.3333333333333333, -0.3333333333333333}, {0.3333333333333333, -1.3333333333333333, 0.6666666666666666, 0.6666666666666666}, {-0.16666666666666666, -0.3333333333333333, 0.16666666666666666, 0.6666666666666666}}, inverse);
        assertMatrix(new double[][]{{1, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}}, a.multiply(inverse));
        assertMatrix(new double[][]{{1, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}}, inverse.multiply(a));
    }

    @Test
    void solveByGaussianElimination() {
        Vector4 right = new Vector4(-1, 3, 5, 6);
        Vector4 solution = a.solve(right);
        assertArrayEquals(new double[]{1, -2, 3, 4}, solution.toArray(), EPS);
        assertArrayEquals(right.toArray(), a.multiply(solution).toArray(), EPS);
        assertArrayEquals(new double[]{0, 0, 0, 0}, a.solve(new Vector4()).toArray(), EPS);
    }

    @Test
    void singularMatrix() {
        Matrix4 singular = new Matrix4(new double[][]{{0, 2, 1, 0}, {1, 1, 0, 1}, {2, 0, 1, 0}, {0, 2, 1, 0}});
        assertEquals(0, singular.determinant(), EPS);
        assertThrows(ArithmeticException.class, singular::inverse);
        assertThrows(ArithmeticException.class, () -> singular.solve(new Vector4(1, -2, 3, 4)));
        assertThrows(ArithmeticException.class, () -> singular.solve(new Vector4()));
        assertThrows(ArithmeticException.class, () -> Matrix4.zero().inverse());
    }

    @Test
    void smallNonSingularMatrix() {
        double[][] values = new double[4][4];
        for (int i = 0; i < 4; i++) {
            values[i][i] = 1e-15;
        }
        Matrix4 small = new Matrix4(values);
        assertMatrix(new double[][]{{1, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}}, small.multiply(small.inverse()));
        assertArrayEquals(new double[]{1, 1, 1, 1}, small.solve(new Vector4(1e-15, 1e-15, 1e-15, 1e-15)).toArray(), EPS);
    }

    @Test
    void invalidMatrixDimensions() {
        assertThrows(NullPointerException.class, () -> new Matrix4(null));
        assertThrows(IllegalArgumentException.class, () -> new Matrix4(new double[3][4]));
        assertThrows(IllegalArgumentException.class, () -> new Matrix4(new double[4][3]));
        assertThrows(IllegalArgumentException.class, () -> new Matrix4(new double[4][]));
        double[][] values = new double[4][4];
        values[0][0] = Double.NaN;
        assertThrows(IllegalArgumentException.class, () -> new Matrix4(values));
    }

    @Test
    void defensiveCopiesAndImmutableOperations() {
        double[][] values = new double[][]{{0, 2, 1, 0}, {1, 1, 0, 1}, {2, 0, 1, 0}, {0, 1, 0, 2}};
        Matrix4 matrix = new Matrix4(values);
        values[0][0] = 99;
        double[][] copy = matrix.toArray();
        copy[0][0] = 100;
        matrix.add(b);
        matrix.subtract(b);
        matrix.multiply(b);
        matrix.transpose();
        matrix.determinant();
        matrix.inverse();
        matrix.solve(new Vector4(-1, 3, 5, 6));
        assertMatrix(new double[][]{{0, 2, 1, 0}, {1, 1, 0, 1}, {2, 0, 1, 0}, {0, 1, 0, 2}}, matrix);
        assertMatrix(new double[][]{{1, 0, 2, 1}, {0, 3, 1, 0}, {2, 1, 1, 0}, {0, 1, 2, 1}}, b);
    }

    @Test
    void nullOperands() {
        assertThrows(NullPointerException.class, () -> a.add(null));
        assertThrows(NullPointerException.class, () -> a.subtract(null));
        assertThrows(NullPointerException.class, () -> a.multiply((Vector<Vector4>) null));
        assertThrows(NullPointerException.class, () -> a.multiply((Matrix<Matrix4, Vector4>) null));
        assertThrows(NullPointerException.class, () -> a.solve(null));
    }
}
