//transpose the matrix or 2d array

import java.util.*;
public class question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the the row of the matrix : ");
        int r = sc.nextInt();
        System.out.print("enter the coulomb of the matrix : ");
        int c = sc.nextInt();
        int[][] arr = new int[r][c];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        transpose(arr,r,c);
        for (int i = 0; i < r; i++) {
            for (int j = i; j < c; j++) {
                System.out.println(arr[i][j]);
            }
        }

    }

    public static void transpose(int[][] arr,int r,int c){
        for (int i = 0; i < r; i++) {
            for (int j = i; j < c; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

    }



}