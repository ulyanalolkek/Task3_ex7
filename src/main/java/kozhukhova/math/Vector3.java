package kozhukhova.math;

public final class Vector3 extends AbstractVector<Vector3> {
    public Vector3() {
        this(0.0, 0.0, 0.0);
    }

    public Vector3(double x, double y, double z) {
        super(x, y, z);
    }

    public double getX() {
        return get(0);
    }

    public double getY() {
        return get(1);
    }

    public double getZ() {
        return get(2);
    }

    @Override
    protected Vector3 create(double[] values) {
        return new Vector3(values[0], values[1], values[2]);
    }

    /** Векторное произведение определено только для трёхмерных векторов. */
    public Vector3 cross(Vector<Vector3> other) {
        if (other.size() != 3) {
            throw new IllegalArgumentException("Cross product requires a 3D vector");
        }
        return new Vector3(
                getY() * other.get(2) - getZ() * other.get(1),
                getZ() * other.get(0) - getX() * other.get(2),
                getX() * other.get(1) - getY() * other.get(0));
    }
}
