//write the program to check target element is present or not in the array ::

public class INTRO_BINARY {
    public static void main(String[] args) {
        int[] arr = {1,4,7,8,9,10,17};
        int target = 9;
        //boolean binary1 = binary(arr,target);
        boolean binary2 = recursion(arr,0, arr.length-1,target);
        System.out.println(binary2);
        //System.out.println(binary);
    }

    public static boolean binary(int[] arr ,int target){
        int start = 0;
        int end = arr.length-1;
        while (start<=end){
            int mid = (start+end)/2;
            if(arr[mid] == target){
                return true;
            } else if (target<arr[mid]) {
                end = mid-1;
            }else {
                start = mid+1;
            }
        }return false;
    }

    // RECURSION BINARY SEARCH IMPLEMENTATION ::
    public static boolean recursion(int[] arr ,int start,int end ,int target){
        if(start>end){
            return false;
        }
        int mid = (start+end)/2;
        if(target == arr[mid]){
            return true;
        } else if (target<arr[mid]) {
            return recursion(arr,start,mid-1,target);
        }else {
            return recursion(arr,mid+1,end,target);
        }
    }
}
