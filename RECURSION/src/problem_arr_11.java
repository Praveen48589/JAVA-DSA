//write the program to print the array ::
import java.util.*;
public class problem_arr_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,3,4,5};
        int idx = 0;
        array(arr,idx);
    }
    public static void array(int[] arr, int idx ){
        if(idx == arr.length){
            return;
        }
        System.out.println(arr[idx]);
        array(arr,idx+1);
        //System.out.println(arr[idx]); // >> this is used to print for reverse array ::
    }
}

