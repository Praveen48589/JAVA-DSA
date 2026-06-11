public class practice {
    public static void main(String[] args) {
        int[] arr = {2,2,3,3,4,4,4,5,6};
        int target = 4;
        int n = arr.length;
        int index = index(arr,target,n);
        System.out.println(index);
    }
    public static int index(int[] arr, int target, int n){
        int st = 0;
        int end = n-1;
        while (st<=end){
            int mid = st +(end-st)/2;
            if(target == arr[mid]){
                return mid;
            } else if (target<arr[mid]) {
                end = mid-1;
            }
            else{
                st = mid+1;
            }
        }
        return -1;
    }
}
