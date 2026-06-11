// write the program to find the array is divide equal or not in two subarray ::

import java.util.*;
public class question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the length :: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        boolean check = prefix(arr);
        if(check){
            System.out.println("equal partition possible ");
        }else{
            System.out.println("equal partition not possible ");
        }
    }
    public static boolean prefix(int[] arr){
        int prefix_sum = 0;
        int total_sum = total(arr);
        for(int i =1;i<arr.length;i++){
            prefix_sum += arr[i];
            int suffix_sum = total_sum-prefix_sum;
            if(prefix_sum == suffix_sum){
                return true;
            }
        }
        return false;
    }
    public static int total(int[] arr){
        int total = 0;
        for(int i =0;i< arr.length;i++){
            total += arr[i];
        }
        return total;
    }
}
