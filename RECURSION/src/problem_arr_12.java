// write the program to find out the maximum number of the array ::
import java.util.*;
public class problem_arr_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,3,45,76,40,39};
        int idx = 0;
        int ans = array(arr,idx);
        System.out.println(ans);
    }
    public static int array(int[] arr, int idx ){
        int largest = arr[idx];
        if(idx == arr.length-1){
            return arr[idx];
        }
        if(array(arr,idx+1) > largest){
            largest = array(arr,idx+1);
        }
        return largest;


    }
}

