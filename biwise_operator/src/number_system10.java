//write the program take input in array in form of  zero and one and reverse element in row and after that change zero into one and one into zero by using bitwise operator

import java.util.*;
public class number_system10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the row : ");
        int row = sc.nextInt();
        System.out.print("enter the col : ");
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        for(int i =0;i<row;i++){
            for(int j =0;j<col;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i =0;i<row;i++){
            for(int j =0;j<col/2;j++){
                int temp = arr[i][j];
                arr[i][j] = arr[i][row-1-j];
                arr[i][row-1-j] = temp;

            }
        }
        for(int i =0;i<row;i++){
            for(int j =0;j<col;j++){

                int ans = arr[i][j]^1;//0^1=1, 1^1 = 0
                System.out.print(ans+" ");

            }
            System.out.println();
        }


    }
}
