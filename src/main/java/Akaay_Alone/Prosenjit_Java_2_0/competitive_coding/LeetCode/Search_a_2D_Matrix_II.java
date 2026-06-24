package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;

public class Search_a_2D_Matrix_II {
    public static void main(String[] args){
        System.out.println(searchMatrix(getMatrix(),5));
    }
    static public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int row_col= matrix[0].length;
        int row =0, col=row_col-1;
        while(row<n && col>=0){
            if(matrix[row][col]== target){
                return true;
            }else if(matrix[row][col] < target){
                    row++;
            }else{
                col--;
            }
        }
        return false;
    }
    private static int[][] getMatrix(){
       return  new int[][] {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
    }

}
