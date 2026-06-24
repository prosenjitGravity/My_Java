package Akaay_Alone.Prosenjit_Java_2_0.competitive_coding.LeetCode;

public class Set_Matrix_Zeros_78 {

    public static void main(String[] args){
        int[][] arr = getMatrix();
        setZeroes(arr);
    }

    public static void setZeroes(int[][] matrix) {
//        print(matrix);
        int col0 =1, rows= matrix.length, cols= matrix[0].length;
        for(int i=0;i<rows;i++){
            if(matrix[i][0]==0){
                col0 =0;
            }
            for(int j=1;j<cols;j++){
                if(matrix[i][j]== 0){
                    matrix[i][0] = matrix[0][j] =0;
                }
            }
        }
        print(matrix);

        for(int i=rows-1;i>=0;i--){
            for(int j= cols -1 ;j>=1;j--){
                if(matrix[i][0] == 0 || matrix[0][j]==0){
                    matrix[i][j] =0;
                }
            }
            if(col0 ==0 ){
                matrix[i][0] = 0;
            }
        }

        System.out.println("final matrix");
//        print(matrix);

    }

    public static void print(int [][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }


    public static int[][] getMatrix(){
        return new int[][]{{0,1,2,0},{3,4,0,2},{1,3,1,5}};
    }
}
