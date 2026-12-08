package kozhukhova.math;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        demoVector2();
        demoVector3();
        demoVector4();
        demoMatrix3();
        demoMatrix4();
        demoErrors();
    }

    private static void demoVector2() {
        System.out.println("\n=== Vector2 ===");
        Vector2 a = new Vector2(3, 4);
        Vector2 b = new Vector2(1, 2);
        demoVectors(a, b);
    }

    private static void demoVector3() {
        System.out.println("\n=== Vector3 ===");
        Vector3 a = new Vector3(1, 2, 2);
        Vector3 b = new Vector3(4, 5, 6);
        demoVectors(a, b);
        printVector("Векторное произведение a x b", a.cross(b));
    }

    private static void demoVector4() {
        System.out.println("\n=== Vector4 ===");
        Vector4 a = new Vector4(1, 2, 2, 4);
        Vector4 b = new Vector4(4, 3, 2, 1);
        demoVectors(a, b);
    }

    // Общие операции для векторов любой из трёх размерностей.
    private static <V extends Vector<V>> void demoVectors(V a, V b) {
        printVector("Вектор a", a);
        printVector("Вектор b", b);
        printVector("Сложение a + b", a.add(b));
        printVector("Вычитание a - b", a.subtract(b));
        printVector("Умножение a * 2", a.multiply(2));
        printVector("Деление a / 2", a.divide(2));
        System.out.println("Длина a: " + a.length());
        printVector("Нормализация a", a.normalize());
        System.out.println("Длина нормализованного a: " + a.normalize().length());
        System.out.println("Скалярное произведение a * b: " + a.dot(b));
    }

    private static void demoMatrix3() {
        System.out.println("\n=== Matrix3 ===");
        Matrix3 a = new Matrix3(new double[][] {
                {2, 1, 0},
                {0, 3, 1},
                {0, 0, 4}
        });
        Matrix3 b = new Matrix3(new double[][] {
                {1, 2, 3},
                {0, 1, 2},
                {1, 0, 1}
        });
        Vector3 v = new Vector3(1, 2, 3);

        demoMatrices(a, b, v);
        printMatrix("Нулевая матрица", Matrix3.zero());
        printMatrix("Единичная матрица", Matrix3.identity());
    }

    private static void demoMatrix4() {
        System.out.println("\n=== Matrix4 ===");
        Matrix4 a = new Matrix4(new double[][] {
                {2, 1, 0, 0},
                {0, 3, 1, 0},
                {0, 0, 4, 1},
                {0, 0, 0, 5}
        });
        Matrix4 b = new Matrix4(new double[][] {
                {1, 2, 0, 0},
                {0, 1, 2, 0},
                {0, 0, 1, 2},
                {1, 0, 0, 1}
        });
        Vector4 v = new Vector4(1, 2, 3, 4);

        demoMatrices(a, b, v);
        printMatrix("Нулевая матрица", Matrix4.zero());
        printMatrix("Единичная матрица", Matrix4.identity());
    }

    // Общие операции для квадратных матриц 3x3 и 4x4.
    private static <M extends Matrix<M, V>, V extends Vector<V>>
    void demoMatrices(M a, M b, V v) {
        printMatrix("Матрица A", a);
        printMatrix("Матрица B", b);
        printMatrix("Сложение A + B", a.add(b));
        printMatrix("Вычитание A - B", a.subtract(b));
        printVector("Вектор-столбец v", v);
        printVector("Умножение A * v", a.multiply(v));
        printMatrix("Перемножение A * B", a.multiply(b));
        printMatrix("Транспонирование A", a.transpose());

        System.out.println("Определитель A: " + a.determinant());
        M inverse = a.inverse();
        printMatrix("Обратная матрица A", inverse);
        printMatrix("Проверка A * A^(-1)", a.multiply(inverse));

        // Решаем систему A * x = v методом Гаусса.
        V x = a.solve(v);
        printVector("Решение СЛАУ A * x = v", x);
        printVector("Проверка A * x (должно равняться v)", a.multiply(x));
    }

    private static void demoErrors() {
        System.out.println("\n=== Обработка ошибок ===");
        try {
            new Vector2(3, 4).divide(0);
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль: " + e.getMessage());
        }
        try {
            new Vector3(0, 0, 0).normalize();
        } catch (ArithmeticException e) {
            System.out.println("Нормализация нулевого вектора: " + e.getMessage());
        }
        try {
            Matrix3.zero().inverse();
        } catch (ArithmeticException e) {
            System.out.println("Обращение вырожденной матрицы: " + e.getMessage());
        }
    }

    private static void printVector(String title, Vector<?> vector) {
        System.out.println(title + ": " + Arrays.toString(vector.toArray()));
    }

    private static void printMatrix(String title, Matrix<?, ?> matrix) {
        System.out.println(title + ":");
        for (double[] row : matrix.toArray()) {
            System.out.println(Arrays.toString(row));
        }
    }
}
