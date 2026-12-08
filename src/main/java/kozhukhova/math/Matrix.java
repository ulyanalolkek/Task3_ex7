package kozhukhova.math;

public interface Matrix<M extends Matrix<M, V>, V extends Vector<V>> {
    int size();
    double get(int row, int column);
    double[][] toArray();
    M add(Matrix<M, V> other);
    M subtract(Matrix<M, V> other);
    V multiply(Vector<V> vector);
    M multiply(Matrix<M, V> other);
    M transpose();
    double determinant();
    M inverse();
    V solve(Vector<V> right);
}
