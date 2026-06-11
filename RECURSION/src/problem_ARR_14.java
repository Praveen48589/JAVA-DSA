//write the program to find out the x element in the ARRAy ::

import java.util.*;
public class problem_ARR_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4, 5};
        System.out.print("enter number x : ");
        int x = sc.nextInt();
        boolean ans = find(arr, 0,x);
        if(ans){
            System.out.println("yes");
        }else{
            System.out.println("no");
        }
    }
    public static boolean find(int[] arr , int idx,int x){
        if(idx > arr.length-1){
            return false;
        }
        if(x == arr[idx]){ // it is return the true value ::
            return true;
        }
        return find(arr,idx+1,x); // it is return the false <<it is work like else condition >>





    }
}
