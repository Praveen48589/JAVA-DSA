//another format of the transpose of the matrix ::

import java.util.Scanner;
public class question4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input matrix size
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] matrix = new int[rows][cols];

        // Input matrix elements
        System.out.println("Enter matrix elements (row by row):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // Call the function to transpose
        int[][] transpose = transposeMatrix(matrix);

        rotate(transpose);
        printMatrix(transpose);
    }

    // 🔁 Function to transpose a matrix
    public static int[][] transposeMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int[][] result = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = matrix[i][j];
            }
        }

        return result;
    }

    public static void rotate(int[][] matrix){
        int row = matrix.length;
        int col = matrix[0].length;

        for(int i =0;i<row;i++){
            for(int j =0;j<col/2;j++){
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[i][col-1-j];
                    matrix[i][col-1-j] = temp;
            }
        }

    }

    // 📋 Function to print a matrix
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
