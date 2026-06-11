//write the program to check element target is present in the rotated sorted array if it is present there print true if not print false ::


public class PROBLEM_5 {
    public static void main(String[] args) {
        int [] arr = {1,1,1,1,0,1,1};
        int target =  0;
        boolean  index = index(arr,target);
        System.out.println(index);


    }
    public static boolean index(int[] arr,int target){
        int start = 0;
        int n =arr.length;
        int end = n-1;
        while (start<=end){
            int mid = start+(end-start)/2;
            if(target == arr[mid]){
                return true;
            }else{
                if(arr[mid] < arr[n-1]){
                    if(target>arr[mid] && target>=arr[end]){
                        start = mid+1;
                    }else {
                        end = mid-1;
                    }

                }
                else{
                    if(target>=arr[start] && target <arr[mid]){
                        end = mid-1;
                    }else {
                        start = mid+1;
                    }
                }
            }
        }
        return false;
    }
}
