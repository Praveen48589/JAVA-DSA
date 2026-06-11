//write the program to sum of  total element of the array ::

import java.util.*;
public class problem_arr_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,3,4,5};
        int idx = 0;
        int ans = array(arr,idx);
        System.out.println(ans);
    }
    public static int array(int[] arr, int idx ){
        if(idx == arr.length-1){
            return arr[idx];
        }
        int sum = arr[idx] + array(arr,idx+1);
        return sum;


    }
}

