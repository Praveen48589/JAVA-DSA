//write the program to find minimum element from rotated sorted array ::
//TRICK >> comapare mid element from the end element of the rotated sorted array ::

public class PROBLEM_3 {
    public static void main(String[] args) {
        int[] arr = {5,6,7,8,1,10,2,3,4};
        int ans = sorted(arr);
        System.out.println(ans);
    }

    public static int sorted(int[] arr){
        int start = 0;
        int n = arr.length;
        int end = n-1;
        int ans = -1;
        while (start<=end){
            int mid = start+(end-start)/2;
            if(arr[mid]<=arr[n-1]){
                end = mid-1;
                ans = arr[mid];// in this code block ans is present  because small element always found in the smallest element side ::
            }else {
                start = mid+1;
            }
        }
        return ans;

    }
}
