package kozhukhova.math;

public final class Vector4 extends AbstractVector<Vector4> {
    public Vector4() {
        this(0.0, 0.0, 0.0, 0.0);
    }

    public Vector4(double x, double y, double z, double w) {
        super(x, y, z, w);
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

    public double getW() {
        return get(3);
    }

    @Override
    protected Vector4 create(double[] values) {
        return new Vector4(values[0], values[1], values[2], values[3]);
    }
}
