public class ceiling_number {
    public static void main(String[] args) {
        int[] arr  = {2,3,5,9,14,16,18};
        int target = 19;
        int arr1 = arr2(arr,target);
        System.out.println(arr[arr1]);
    }

    public static int arr2(int[] arr, int target){
        int start = 0;
        int end = arr.length -1;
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
        return start;

    }
}
