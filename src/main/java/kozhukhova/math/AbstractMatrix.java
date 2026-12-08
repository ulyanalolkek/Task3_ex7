package kozhukhova.math;

import java.util.Objects;


abstract class AbstractMatrix<M extends Matrix<M, V>, V extends Vector<V>>
        implements Matrix<M, V> {
    private final double[][] values;

    protected AbstractMatrix(int size, double[][] values) {
        Objects.requireNonNull(values, "Matrix must not be null");
        if (values.length != size) {
            throw new IllegalArgumentException("Wrong number of rows");
        }
        this.values = new double[size][size];
        for (int row = 0; row < size; row++) {
            if (values[row] == null || values[row].length != size) {
                throw new IllegalArgumentException("Wrong number of columns");
            }
            for (int col = 0; col < size; col++) {
                if (!Double.isFinite(values[row][col])) {
                    throw new IllegalArgumentException("Matrix elements must be finite");
                }
                this.values[row][col] = values[row][col];
            }
        }
    }

    protected abstract M create(double[][] values);
    protected abstract V createVector(double[] values);

    @Override
    public int size() {
        return values.length;
    }

    @Override
    public double get(int row, int column) {
        return values[row][column];
    }

    @Override
    public double[][] toArray() {
        double[][] result = new double[size()][];
        for (int i = 0; i < size(); i++) {
            result[i] = values[i].clone();
        }
        return result;
    }

    private void checkSize(Matrix<M, V> other) {
        Objects.requireNonNull(other, "Matrix must not be null");
        if (other.size() != size()) {
            throw new IllegalArgumentException("Matrix sizes must match");
        }
    }

    private void checkSize(Vector<V> vector) {
        Objects.requireNonNull(vector, "Vector must not be null");
        if (vector.size() != size()) {
            throw new IllegalArgumentException("Matrix and vector sizes must match");
        }
    }

    @Override
    public M add(Matrix<M, V> other) {
        checkSize(other);
        double[][] result = new double[size()][size()];
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                result[i][j] = get(i, j) + other.get(i, j);
            }
        }
        return create(result);
    }

    @Override
    public M subtract(Matrix<M, V> other) {
        checkSize(other);
        double[][] result = new double[size()][size()];
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                result[i][j] = get(i, j) - other.get(i, j);
            }
        }
        return create(result);
    }

    @Override
    public V multiply(Vector<V> vector) {
        checkSize(vector);
        double[] result = new double[size()];
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                result[i] += get(i, j) * vector.get(j);
            }
        }
        return createVector(result);
    }

    @Override
    public M multiply(Matrix<M, V> other) {
        checkSize(other);
        double[][] result = new double[size()][size()];
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                for (int k = 0; k < size(); k++) {
                    result[i][j] += get(i, k) * other.get(k, j);
                }
            }
        }
        return create(result);
    }

    @Override
    public M transpose() {
        double[][] result = new double[size()][size()];
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                result[j][i] = get(i, j);
            }
        }
        return create(result);
    }

    @Override
    public double determinant() {
        return GaussianElimination.determinant(values);
    }

    @Override
    public M inverse() {
        return create(GaussianElimination.inverse(values));
    }

    @Override
    public V solve(Vector<V> right) {
        checkSize(right);
        return createVector(GaussianElimination.solve(values, right.toArray()));
    }
}
