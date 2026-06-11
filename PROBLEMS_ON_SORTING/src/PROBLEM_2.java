//in this array present both positive and negative array to print all negative element on the left hand side and positive on the right hand side in any order ::
//with linear time ::
public class PROBLEM_2 {
    public static void main(String[] args) {
        int[] arr = {19,-20,7,-4,-3,11,-5,3};
        arrange(arr);
        for(int val : arr){
            System.out.println(val);
        }
    }

    public static void arrange(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start<end){
            while (arr[start]<0)start++;
            while (arr[end]>=0)end--;
            if(start<end){
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;

            }
        }

    }
}
