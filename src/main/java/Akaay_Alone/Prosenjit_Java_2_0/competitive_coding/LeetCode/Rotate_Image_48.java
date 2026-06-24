package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;

public class Rotate_Image_48 {
    public static void main(String[] args) {
        printMatrix(getMatrix());
        System.out.println("after transpose the matrix is : ");
        printMatrix(transposeMatrix(getMatrix()));
        System.out.println("After transpose and reverse the matrix is : ");
        printMatrix(reverseMatrix(transposeMatrix(getMatrix())));
    }

    static int[][] transposeMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix[i].length; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        return matrix;
    }

    static private int[][] reverseMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            int start = 0;
            int end = matrix[0].length - 1;
            while (start < end) {
                int temp = matrix[i][start];
                matrix[i][start] = matrix[i][end];
                matrix[i][end] = temp;
                start++;
                end--;
            }
        }
        return matrix;
    }

    static void printMatrix(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(" " + arr[i][j]);
            }
            System.out.println();
        }
    }

    static int[][] getMatrix() {
        return new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    }
}
