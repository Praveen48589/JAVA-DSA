
import java.util.*;
public class problem_imp_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {10,30,40,20};
        int ans = find(arr, arr.length,0);
        System.out.println(ans);
    }

    public  static int find(int[] arr, int n,int idx){
        if(idx == n-1){
            return 0;
        }
        int op1 = find(arr,n, idx+1) + Math.abs(arr[idx+1] - arr[idx]);
        if(idx == n-2) return op1;
        int op2 = find(arr,n,idx+2) + Math.abs(arr[idx+2] - arr[idx]);
        return Math.min(op1,op2);

    }
}