//write the program for multiplication of the matrix ::

import java.util.*;
public class question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the the row of 1 matrix : ");
        int r1 = sc.nextInt();
        System.out.print("enter the coulomb of 1 matrix : ");
        int c1 = sc.nextInt();
        int[][] arr1 = new int[r1][c1];
        for(int i =0;i<r1;i++){
            for(int j=0;j<c1;j++){
                arr1[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        System.out.print("enter the the row of 2 matrix : ");
        int r2 = sc.nextInt();
        System.out.print("enter the coulomb of 1 matrix : ");
        int c2 = sc.nextInt();
        int[][] arr2 = new int[r2][c2];
        for(int i =0;i<r2;i++){
            for(int j=0;j<c2;j++){
                arr2[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        int[][] sum1 = sum(arr1,arr2,r1,c1,r2,c2);
        for(int i =0;i< sum1.length;i++){
            for(int j=0;j<sum1[i].length;j++){
                System.out.println(sum1[i][j] + " ");
            }
            System.out.println();
        }

    }

    public static int[][] sum(int[][] arr1 , int[][] arr2 ,int r1,int c1,int r2,int c2){
        if(c1 != r2){
            System.out.println("multiplication not possible :: ");
        }
        int[][] mult = new int[r1][c2];


        for(int i =0;i<r1;i++){
            for(int j=0;j<c2;j++){
                for(int k =0;k<c2;k++){// triple loop i run because i want whole sum of the triple loop in second j and first i loop value ::
                    mult[i][j]+=(arr1[i][k]*arr2[k][j]);
                }

            }

        }
        return mult;

    }
}