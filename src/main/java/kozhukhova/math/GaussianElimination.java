package kozhukhova.math;

/** Метод Гаусса  */
final class GaussianElimination {
    private static final double EPS = 1e-12;

    private GaussianElimination() {
    }

    private static double[][] copy(double[][] source) {
        double[][] result = new double[source.length][];
        for (int i = 0; i < source.length; i++) {
            result[i] = source[i].clone();
        }
        return result;
    }

    /** Прямой ход. Одни и те же преобразования строк выполняются для A и B. */
    private static double eliminate(double[][] a, double[][] b, boolean checkTolerance) {
        int n = a.length;
        double[] scales = new double[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                scales[i] = Math.max(scales[i], Math.abs(a[i][j]));
            }
        }
        double determinant = 1.0;
        for (int col = 0; col < n; col++) {
            int pivot = col;
            double best = -1.0;
            for (int row = col; row < n; row++) {
                double ratio = scales[row] == 0.0 ? 0.0 : Math.abs(a[row][col]) / scales[row];
                if (ratio > best) {
                    best = ratio;
                    pivot = row;
                }
            }
            if (a[pivot][col] == 0.0 || (checkTolerance && best <= EPS)) {
                throw new ArithmeticException("Matrix is singular or nearly singular");
            }
            if (pivot != col) {
                double[] temp = a[pivot];
                a[pivot] = a[col];
                a[col] = temp;
                double scale = scales[pivot];
                scales[pivot] = scales[col];
                scales[col] = scale;
                if (b != null) {
                    temp = b[pivot];
                    b[pivot] = b[col];
                    b[col] = temp;
                }
                determinant = -determinant;
            }
            double diagonal = a[col][col];
            determinant *= diagonal;
            for (int row = col + 1; row < n; row++) {
                double factor = a[row][col] / diagonal;
                a[row][col] = 0.0;
                for (int j = col + 1; j < n; j++) {
                    a[row][j] -= factor * a[col][j];
                }
                if (b != null) {
                    for (int j = 0; j < b[row].length; j++) {
                        b[row][j] -= factor * b[col][j];
                    }
                }
            }
        }
        return determinant;
    }

    static double determinant(double[][] matrix) {
        try {
            return eliminate(copy(matrix), null, false);
        } catch (ArithmeticException e) {
            return 0.0;
        }
    }

    /** Решает AX = B, выполняя прямой и обратный ход метода Гаусса. */
    private static double[][] solveSystem(double[][] matrix, double[][] right) {
        double[][] a = copy(matrix);
        double[][] b = copy(right);
        eliminate(a, b, true);
        int n = a.length;
        double[][] x = new double[n][b[0].length];
        for (int row = n - 1; row >= 0; row--) {
            for (int col = 0; col < b[row].length; col++) {
                double value = b[row][col];
                for (int j = row + 1; j < n; j++) {
                    value -= a[row][j] * x[j][col];
                }
                x[row][col] = value / a[row][row];
            }
        }
        return x;
    }

    static double[] solve(double[][] matrix, double[] right) {
        int n = matrix.length;
        double[][] b = new double[n][1];
        for (int i = 0; i < n; i++) {
            b[i][0] = right[i];
        }
        double[][] solution = solveSystem(matrix, b);
        double[] result = new double[n];
        for (int i = 0; i < n; i++) {
            result[i] = solution[i][0];
        }
        return result;
    }

    static double[][] inverse(double[][] matrix) {
        // Обратная матрица — решение системы AX = I.
        int n = matrix.length;
        double[][] identity = new double[n][n];
        for (int i = 0; i < n; i++) {
            identity[i][i] = 1.0;
        }
        return solveSystem(matrix, identity);
    }
}
