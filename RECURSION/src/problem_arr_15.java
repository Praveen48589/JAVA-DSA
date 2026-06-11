//write the program to find out the index of x element in the ARRAY ::

import java.util.*;
public class problem_arr_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4, 5,3,56,3};
        System.out.print("enter number x : ");
        int x = sc.nextInt();
        find(arr, 0,x);
        //System.out.println(ans);

    }
    public static void find(int[] arr , int idx,int x){
        if(idx > arr.length-1){
            return;
        }
        if(x == arr[idx]){
            System.out.println(idx);;
        }
        find(arr,idx+1,x);
    }
}
