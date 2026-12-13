import java.util.Arrays;

public class MatrixMultiplication {
    static int[][] multiply(int[][] a, int[][] b) {
        int rowsA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;

        int[][] result = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return result;
    }

    static void printMatrix(int[][] matrix) {
        System.out.println(Arrays.deepToString(matrix));
    }

    public static void main(String[] args) {
        int[][] a1 = {{1, 2}, {3, 4}};
        int[][] b1 = {{5, 6}, {7, 8}};
        printMatrix(multiply(a1, b1));

        int[][] a2 = {{1, 2, 3}};
        int[][] b2 = {{4}, {5}, {6}};
        printMatrix(multiply(a2, b2));
    }
}
