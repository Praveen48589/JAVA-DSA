//write the program for you have n*n matrix and create spiral matrix from 1 t0 n^2 ::

//write the program for the print the spiral element of the ,, spiral element means
// 1 2 3
// 4 5 6
// 7 8 9         >>>output >>> 1 2 3 6 9 8 7 4 5

import java.util.Scanner;
public class question7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] spiral = spiral(n);
        for(int i =0;i< spiral.length;i++){
            for(int j =0;j<spiral[i].length;j++){
                System.out.print(spiral[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static int[][] spiral(int n){
        int left_col = 0,top_row = 0,bottom_row = n-1,right_col = n-1;
        int[][] arr = new int[n][n];
        int curr = 1;
        while(curr<=n*n){
            for(int i = left_col;i<=right_col && curr<=n*n;i++){
                arr[top_row][i] = curr;
                curr++;
            }
            top_row++;
            for(int i = top_row;i<=bottom_row && curr<=n*n;i++){
                arr[i][right_col] = curr;
                curr++;
            }
            right_col--;
            for(int i =right_col;i>=left_col && curr<=n*n;i--){
                arr[bottom_row][i] = curr;
                curr++;
            }
            bottom_row--;
            for(int i =bottom_row;i>=top_row && curr<=n*n;i--){
                arr[i][left_col] = curr;
                curr++;
            }
            left_col++;
        }
        return arr;
    }
}


