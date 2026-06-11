import java.util.*;
public class sum_even_row_2d {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the row : ");
        int row = sc.nextInt();
        System.out.print("enter the columb : ");
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i=0;i<row;i++){
            int sum =0;
            for(int j=0;j<col;j++){
                sum += arr[i][j];

            }
            System.out.print(sum + " ");
        }


    }
}
