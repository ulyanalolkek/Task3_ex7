package kozhukhova.math;


public final class Matrix3 extends AbstractMatrix<Matrix3, Vector3> {
    public Matrix3() {
        this(new double[3][3]);
    }

    public Matrix3(double[][] values) {
        super(3, values);
    }

    public static Matrix3 zero() {
        return new Matrix3();
    }

    public static Matrix3 identity() {
        double[][] values = new double[3][3];
        for (int i = 0; i < 3; i++) {
            values[i][i] = 1.0;
        }
        return new Matrix3(values);
    }

    @Override
    protected Matrix3 create(double[][] values) {
        return new Matrix3(values);
    }

    @Override
    protected Vector3 createVector(double[] values) {
        return new Vector3(values[0], values[1], values[2]);
    }
}
