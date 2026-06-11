// write th program to find the sum under the range from l to r and arr indexing start from 1 , not 0

import java.util.*;
public class question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the length :: ");
        int n = sc.nextInt();
        int[] arr = new int[n+1];
        for(int i=1;i<=n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("enter the initial range :: ");
        int l = sc.nextInt();
        System.out.print("enter the final range :: ");
        int r = sc.nextInt();
        int pre1 = prefix(arr,l);
        //System.out.println(pre1);
        int pre2 = prefix(arr,r);
        int ans = pre2-pre1+arr[l];
        System.out.println(ans);
        //System.out.println(pre2);


    }

    public static int prefix(int[] arr,int l){
        int sum = 0;
        for(int i =1;i<=l;i++){
            sum += arr[i];
        }
        return sum;
    }
}
