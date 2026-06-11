public class asse_dec_searching { // it must be an array will be sorted ::
    public static void main(String[] args) {
        int[] arr = {90,89,67,56,45,43,34,32,23,9,8};
        int target = 23;
        int arr123 = arr1(arr,target);
        System.out.println(arr123);
    }
    public static int arr1(int[] arr,int target){
        boolean check = checking(arr); // to check sorted array is ascending or descending ::
        int start = 0;
        int end = arr.length-1;
        while (start<=end){
            int mid = start + (end-start)/2;
            if(check){                   // if ascending to follow these conditions
                if(target>arr[mid]){
                    start = mid+1;
                } else if (target<arr[mid]) {
                    end = mid-1;
                }else {
                    return mid;
                }
            }else {                    // if descending to follow these conditions ::
                if(target>arr[mid]){
                    end = mid-1;
                } else if (target<arr[mid]) {
                    start = mid+1;
                }else {
                    return mid;
                }

            }
        }
        return -1;
    }


    public static boolean checking(int[] arr){ // checking function of an array is ascending or descending ::
        if(arr[arr.length-1]>arr[0]){
            return true;
        }else{
            return false;
        }
    }
}