//print the pascal triangle

public class question5 {
    public static void main(String[] args) {
        int n = 6;
        int[][] pascal = pascal(n);
        for(int i =0;i<pascal.length;i++){
            for(int j =0;j<pascal[i].length;j++){
                System.out.print(pascal[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static int[][] pascal(int n){
        int[][] ans  = new int[n][];
        for(int i = 0;i<n;i++){
            ans[i] = new int[i+1]; // i+1 it is length of the col in inside the row and you make the new array in row i index ::
            ans[i][0] = ans[i][i] = 1;// first and last value of the triangle is 1;;

            for(int j =1;j<i;j++){
                ans[i][j] = ans[i-1][j] + ans[i-1][j-1];
            }

        }
        return ans;

    }
}