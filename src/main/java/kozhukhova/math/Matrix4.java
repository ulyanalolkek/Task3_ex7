package kozhukhova.math;

public final class Matrix4 extends AbstractMatrix<Matrix4, Vector4> {
    public Matrix4() {
        this(new double[4][4]);
    }

    public Matrix4(double[][] values) {
        super(4, values);
    }

    public static Matrix4 zero() {
        return new Matrix4();
    }

    public static Matrix4 identity() {
        double[][] values = new double[4][4];
        for (int i = 0; i < 4; i++) {
            values[i][i] = 1.0;
        }
        return new Matrix4(values);
    }

    @Override
    protected Matrix4 create(double[][] values) {
        return new Matrix4(values);
    }

    @Override
    protected Vector4 createVector(double[] values) {
        return new Vector4(values[0], values[1], values[2], values[3]);
    }
}
