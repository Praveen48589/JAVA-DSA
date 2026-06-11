//question : : position of an element in infinite sorted array

public class infinite_array_BS {
    public static void main(String[] args) {
        int[] arr  = {2,3,5,9,14,16,18,23,25,28,35,48,57,68,79,89,90};
        int target = 9;
        System.out.println(find(arr,target));
    }
    public static int find(int[] nums,int target){
        int start = 0;
        int end = 1;
        while (target>nums[end]){
            int temp = end+1;
            end = end+(end-start+1)*2;
            start = temp;
        }
        return arr2(nums,target,start,end);
    }

    public static int arr2(int[] arr, int target,int start ,int end){

        while (start<=end){
            int mid = start +(end-start)/2;
            if(target>arr[mid]){
                start = mid+1;
            } else if (target<arr[mid]) {
                end = mid-1;

            }else {
                return mid;
            }
        }
        return end;

    }
}
