package kozhukhova.math;

public interface Vector<V extends Vector<V>> {
    int size();
    double get(int index);
    double[] toArray();
    V add(Vector<V> other);
    V subtract(Vector<V> other);
    V multiply(double scalar);
    V divide(double scalar);
    double length();
    V normalize();
    double dot(Vector<V> other);
}
