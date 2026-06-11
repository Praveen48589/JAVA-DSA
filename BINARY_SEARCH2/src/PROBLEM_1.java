//WRITE THE PROGRAM TO FIND THE FIRST INDEX OF THE ELEMENT IF THEY ARE REPEATING ORDER::

public class PROBLEM_1 {
    public static void main(String[] args) {
        int[] arr = {2,5,5,5,6,6,8,9,9,9};
        int target = 9;//ANS >> 7 BECAUSE 7 IS THE FIRST INDEX OF THE ELEMENT ::
        int occ = occurence(arr,target);
        System.out.println(occ);
    }
    public static int occurence(int[]arr , int target){
        int start = 0;
        int end = arr.length-1;
        while (start<=end){
            int mid = start+(end-start)/2;
            if(target==arr[mid]){
                return mid;
            } else if (target<arr[mid]) {
                end= mid-1;
            }else{
                start = mid+1;
            }
        }
        return -1;
    }

}
