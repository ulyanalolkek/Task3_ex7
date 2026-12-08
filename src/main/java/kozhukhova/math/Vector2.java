package kozhukhova.math;

public final class Vector2 extends AbstractVector<Vector2> {
    public Vector2() {
        this(0.0, 0.0);
    }

    public Vector2(double x, double y) {
        super(x, y);
    }

    public double getX() {
        return get(0);
    }

    public double getY() {
        return get(1);
    }

    @Override
    protected Vector2 create(double[] values) {
        return new Vector2(values[0], values[1]);
    }
}
