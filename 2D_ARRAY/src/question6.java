//write the program for the print the spiral element of the ,, spiral element means
// 1 2 3
// 4 5 6
// 7 8 9         >>>output >>> 1 2 3 6 9 8 7 4 5

import java.util.Scanner;
public class question6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input matrix size
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];
        for(int i =0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        spiral(arr,rows,cols);
    }

    public static void spiral(int[][] arr ,int rows ,int cols){
        int left_col = 0,top_row = 0,bottom_row = rows-1,right_col = cols-1;
        int total = 0;
        while(total<rows*cols){
            for(int i = left_col;i<=right_col && total<rows*cols;i++){
                System.out.print(arr[top_row][i]+" ");
                total++;
            }
            top_row++;

            for(int i = top_row;i<=bottom_row && total<rows*cols;i++){
                System.out.print(arr[i][right_col]+" ");
                total++;
            }
            right_col--;
            for(int i =right_col;i>=left_col && total<rows*cols;i--){
                System.out.print(arr[bottom_row][i]+" ");
                total++;
            }
            bottom_row--;
            for(int i =bottom_row;i>=top_row && total<rows*cols;i--){
                System.out.print(arr[i][left_col]+" ");
                total++;
            }
            left_col++;
        }
    }

}
