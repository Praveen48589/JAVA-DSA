//write the program to find the peak element of the mountain  array
public class PROBLEM_9 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,3,2,1};
        int  index = index(arr);
        System.out.println(index);
    }
    public static int index(int[]arr){
        int start = 0;
        int end = arr.length-1;
        int ans = -1;
        while (start<=end){
            int mid = start+(end-start)/2;
            if(arr[mid]<arr[mid+1]){
                ans = arr[mid+1];
                start = mid+1;
            }else {
                end = mid-1;
            }
        }
        return ans;
    }
}
