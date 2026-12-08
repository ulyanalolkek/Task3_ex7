package math;

import kozhukhova.math.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Matrix3Test {
    private static final double EPS = 1e-9;
    private final Matrix<Matrix3, Vector3> a = new Matrix3(new double[][]{{0, 2, 1}, {1, 1, 0}, {2, 0, 1}});
    private final Matrix<Matrix3, Vector3> b = new Matrix3(new double[][]{{1, 0, 2}, {0, 3, 1}, {2, 1, 1}});

    private void assertMatrix(double[][] expected, Matrix<Matrix3, Vector3> actual) {
        assertEquals(expected.length, actual.size());
        for (int i = 0; i < expected.length; i++) {
            assertArrayEquals(expected[i], actual.toArray()[i], EPS);
        }
    }

    @Test
    void constructorAndGetters() {
        assertEquals(3, a.size());
        assertEquals(2, a.get(0, 1), EPS);
        assertMatrix(new double[][]{{0, 2, 1}, {1, 1, 0}, {2, 0, 1}}, a);
        assertThrows(IndexOutOfBoundsException.class, () -> a.get(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> a.get(0, 3));
    }

    @Test
    void zeroAndIdentity() {
        assertMatrix(new double[][]{{0, 0, 0}, {0, 0, 0}, {0, 0, 0}}, new Matrix3());
        assertMatrix(new double[][]{{0, 0, 0}, {0, 0, 0}, {0, 0, 0}}, Matrix3.zero());
        assertMatrix(new double[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}, Matrix3.identity());
        assertMatrix(a.toArray(), a.multiply(Matrix3.identity()));
        assertMatrix(a.toArray(), Matrix3.identity().multiply(a));
        assertMatrix(new double[][]{{0, 0, 0}, {0, 0, 0}, {0, 0, 0}}, a.multiply(Matrix3.zero()));
    }

    @Test
    void addition() {
        assertMatrix(new double[][]{{1, 2, 3}, {1, 4, 1}, {4, 1, 2}}, a.add(b));
    }

    @Test
    void subtraction() {
        assertMatrix(new double[][]{{-1, 2, -1}, {1, -2, -1}, {0, -1, 0}}, a.subtract(b));
        assertMatrix(new double[][]{{0, 0, 0}, {0, 0, 0}, {0, 0, 0}}, a.subtract(a));
    }

    @Test
    void multiplicationByColumnVector() {
        assertArrayEquals(new double[]{-1, -1, 5}, a.multiply(new Vector3(1, -2, 3)).toArray(), EPS);
        assertArrayEquals(new double[]{0, 0, 0}, a.multiply(new Vector3()).toArray(), EPS);
    }

    @Test
    void matrixMultiplication() {
        assertMatrix(new double[][]{{2, 7, 3}, {1, 3, 3}, {4, 1, 5}}, a.multiply(b));
        assertMatrix(new double[][]{{4, 2, 3}, {5, 3, 1}, {3, 5, 3}}, b.multiply(a));
    }

    @Test
    void transpose() {
        assertMatrix(new double[][]{{0, 1, 2}, {2, 1, 0}, {1, 0, 1}}, a.transpose());
        assertMatrix(a.toArray(), a.transpose().transpose());
    }

    @Test
    void determinant() {
        assertEquals(-4, a.determinant(), EPS);
        assertEquals(1, Matrix3.identity().determinant(), EPS);
        assertEquals(0, Matrix3.zero().determinant(), EPS);
    }

    @Test
    void inverse() {
        Matrix3 inverse = a.inverse();
        assertMatrix(new double[][]{{-0.25, 0.5, 0.25}, {0.25, 0.5, -0.25}, {0.5, -1.0, 0.5}}, inverse);
        assertMatrix(new double[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}, a.multiply(inverse));
        assertMatrix(new double[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}, inverse.multiply(a));
    }

    @Test
    void solveByGaussianElimination() {
        Vector3 right = new Vector3(-1, -1, 5);
        Vector3 solution = a.solve(right);
        assertArrayEquals(new double[]{1, -2, 3}, solution.toArray(), EPS);
        assertArrayEquals(right.toArray(), a.multiply(solution).toArray(), EPS);
        assertArrayEquals(new double[]{0, 0, 0}, a.solve(new Vector3()).toArray(), EPS);
    }

    @Test
    void singularMatrix() {
        Matrix3 singular = new Matrix3(new double[][]{{0, 2, 1}, {1, 1, 0}, {0, 2, 1}});
        assertEquals(0, singular.determinant(), EPS);
        assertThrows(ArithmeticException.class, singular::inverse);
        assertThrows(ArithmeticException.class, () -> singular.solve(new Vector3(1, -2, 3)));
        assertThrows(ArithmeticException.class, () -> singular.solve(new Vector3()));
        assertThrows(ArithmeticException.class, () -> Matrix3.zero().inverse());
    }

    @Test
    void smallNonSingularMatrix() {
        double[][] values = new double[3][3];
        for (int i = 0; i < 3; i++) {
            values[i][i] = 1e-15;
        }
        Matrix3 small = new Matrix3(values);
        assertMatrix(new double[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}, small.multiply(small.inverse()));
        assertArrayEquals(new double[]{1, 1, 1}, small.solve(new Vector3(1e-15, 1e-15, 1e-15)).toArray(), EPS);
    }

    @Test
    void invalidMatrixDimensions() {
        assertThrows(NullPointerException.class, () -> new Matrix3(null));
        assertThrows(IllegalArgumentException.class, () -> new Matrix3(new double[2][3]));
        assertThrows(IllegalArgumentException.class, () -> new Matrix3(new double[3][2]));
        assertThrows(IllegalArgumentException.class, () -> new Matrix3(new double[3][]));
        double[][] values = new double[3][3];
        values[0][0] = Double.NaN;
        assertThrows(IllegalArgumentException.class, () -> new Matrix3(values));
    }

    @Test
    void defensiveCopiesAndImmutableOperations() {
        double[][] values = new double[][]{{0, 2, 1}, {1, 1, 0}, {2, 0, 1}};
        Matrix3 matrix = new Matrix3(values);
        values[0][0] = 99;
        double[][] copy = matrix.toArray();
        copy[0][0] = 100;
        matrix.add(b);
        matrix.subtract(b);
        matrix.multiply(b);
        matrix.transpose();
        matrix.determinant();
        matrix.inverse();
        matrix.solve(new Vector3(-1, -1, 5));
        assertMatrix(new double[][]{{0, 2, 1}, {1, 1, 0}, {2, 0, 1}}, matrix);
        assertMatrix(new double[][]{{1, 0, 2}, {0, 3, 1}, {2, 1, 1}}, b);
    }

    @Test
    void nullOperands() {
        assertThrows(NullPointerException.class, () -> a.add(null));
        assertThrows(NullPointerException.class, () -> a.subtract(null));
        assertThrows(NullPointerException.class, () -> a.multiply((Vector<Vector3>) null));
        assertThrows(NullPointerException.class, () -> a.multiply((Matrix<Matrix3, Vector3>) null));
        assertThrows(NullPointerException.class, () -> a.solve(null));
    }

    @Test
    void incorrectSizeViaInterface() {
        Vector<Vector3> wrongVector = new AbstractVector<Vector3>(1, 2) {
            @Override
            protected Vector3 create(double[] values) {
                return new Vector3(values[0], values[1], 0);
            }
        };
        Matrix<Matrix3, Vector3> wrongMatrix = new AbstractMatrix<Matrix3, Vector3>(2, new double[2][2]) {
            @Override
            protected Matrix3 create(double[][] values) {
                throw new UnsupportedOperationException();
            }

            @Override
            protected Vector3 createVector(double[] values) {
                throw new UnsupportedOperationException();
            }
        };
        assertThrows(IllegalArgumentException.class, () -> a.multiply(wrongVector));
        assertThrows(IllegalArgumentException.class, () -> a.solve(wrongVector));
        assertThrows(IllegalArgumentException.class, () -> a.add(wrongMatrix));
        assertThrows(IllegalArgumentException.class, () -> a.subtract(wrongMatrix));
        assertThrows(IllegalArgumentException.class, () -> a.multiply(wrongMatrix));
    }

    @Test
    void nearlySingularMatrix() {
        Matrix3 near = new Matrix3(new double[][]{{1, 1, 0}, {1, 1 + 1e-14, 0}, {0, 0, 1}});
        assertThrows(ArithmeticException.class, near::inverse);
        assertThrows(ArithmeticException.class, () -> near.solve(new Vector3(1, 1, 1)));
    }
}
