import java.util.*;
public class find_element_2d {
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
        int largest = arr[0][0];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(arr[i][j]>largest){
                    largest = arr[i][j];
                }

            }
        }
        System.out.print("maximum is :: "+largest);

    }
}
