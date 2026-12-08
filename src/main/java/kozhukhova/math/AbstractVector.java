package kozhukhova.math;

import java.util.Objects;


abstract class AbstractVector<V extends Vector<V>> implements Vector<V> {
    private final double[] coordinates;

    protected AbstractVector(double... coordinates) {
        this.coordinates = coordinates.clone();
    }

    protected abstract V create(double[] values);

    @Override
    public int size() {
        return coordinates.length;
    }

    @Override
    public double get(int index) {
        return coordinates[index];
    }

    @Override
    public double[] toArray() {
        return coordinates.clone();
    }

    private void checkSize(Vector<V> other) {
        Objects.requireNonNull(other, "Vector must not be null");
        if (other.size() != size()) {
            throw new IllegalArgumentException("Vector sizes must match");
        }
    }

    @Override
    public V add(Vector<V> other) {
        checkSize(other);
        double[] result = new double[size()];
        for (int i = 0; i < size(); i++) {
            result[i] = get(i) + other.get(i);
        }
        return create(result);
    }

    @Override
    // вычитание векторов, те получить третий вектор
    public V subtract(Vector<V> other) {
        checkSize(other);
        double[] result = new double[size()];
        for (int i = 0; i < size(); i++) {
            result[i] = get(i) - other.get(i);
        }
        return create(result);
    }

    @Override
    public V multiply(double scalar) {
        double[] result = new double[size()];
        for (int i = 0; i < size(); i++) {
            result[i] = get(i) * scalar;
        }
        return create(result);
    }

    @Override
    public V divide(double scalar) {
        if (scalar == 0.0) {
            throw new ArithmeticException("Division by zero");
        }
        double[] result = new double[size()];
        for (int i = 0; i < size(); i++) {
            result[i] = get(i) / scalar;
        }
        return create(result);
    }

    @Override
    public double length() {
        double result = 0.0;
        for (double coordinate : coordinates) {
            result = Math.hypot(result, coordinate);
        }
        return result;
    }

    @Override
    public V normalize() {
        // Масштабирование защищает от переполнения и потери очень малых чисел.
        double max = 0.0;
        for (double coordinate : coordinates) {
            max = Math.max(max, Math.abs(coordinate));
        }
        if (max == 0.0 || !Double.isFinite(max)) {
            throw new ArithmeticException("Cannot normalize zero or non-finite vector");
        }
        V scaled = divide(max);
        return scaled.divide(scaled.length());
    }

    @Override
    // Скалярное произведение
    public double dot(Vector<V> other) {
        checkSize(other);
        double result = 0.0;
        for (int i = 0; i < size(); i++) {
            result += get(i) * other.get(i);
        }
        return result;
    }
}
