// write the program for sum of the given coordinate of the rectangle in array ::

import java.util.Scanner;
public class question8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the rows :: ");
        int row = sc.nextInt();
        System.out.print("enter the coulombs :: ");
        int col = sc.nextInt();
        int[][] arr = new  int[row][col];
        for(int i =0;i<row;i++){
            for(int j =0;j<col;j++){
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        System.out.print("enter the r1 : ");//row coordinate
        int r1 = sc.nextInt();
        System.out.print("enter the l1 : ");//col coordinate
        int l1 = sc.nextInt();
        System.out.print("enter the r2 : ");// another row coordinate
        int r2 = sc.nextInt();
        System.out.print("enter the l2 : ");// another col coordinate ::
        int l2 = sc.nextInt();


        int sum = sum1(arr,row,col,l1,r1);
        System.out.println("sum is : "+sum);
    }

//    public static int sum(int[][] arr,int row,int col,int l1 ,int r1 ,int l2, int r2){
//        int sum = 0;
//        for(int i =r1 ;i<=r2;i++){
//            for(int j = l1;j<=l2;j++){
//                sum += arr[i][j];
//            }
//        }
//        return sum;
//    }

    public static int sum1(int[][] arr,int row,int col,int l1,int r1){
        int sum = 0;
        for(int i= 1;i<=l1;i++){
            sum = arr[r1][i];
        }

        return sum;
    }
}


