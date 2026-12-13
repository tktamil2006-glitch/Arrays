public class TransposeAndSymmetric {
    static int[][] transpose(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] t = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                t[j][i] = matrix[i][j];
            }
        }
        return t;
    }

    static boolean isSymmetric(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        if (rows != cols) {
            return false;
        }

        for (int i = 0; i < rows; i++) {
            for (int j = i + 1; j < cols; j++) {
                if (matrix[i][j] != matrix[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    static void checkMatrix(int[][] matrix) {
        int[][] t = transpose(matrix);
        System.out.println("Transpose:");
        for (int[] row : t) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
        System.out.println("Symmetric: " + (isSymmetric(matrix) ? "Yes" : "No"));
    }

    public static void main(String[] args) {
        int[][] m1 = {{1, 2}, {3, 4}};
        checkMatrix(m1);

        int[][] m2 = {{1, 2}, {2, 1}};
        checkMatrix(m2);
    }
}
