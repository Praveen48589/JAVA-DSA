// write the progarm to find in mountain array and it very useful and it is leetcode question (find in mountain array) type :: HARD
public class most_imp {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,3,1};
        int target = 3;
        int search = searching(arr);
        int check = asscen(arr,search,target);
        int check2 = descen(arr,search+1,arr.length-1,target);
        if(check!=-1){
            System.out.println(check);
        }else{
            System.out.println(check2);
        }


    }

    public static int searching(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while (start<end){
            int mid = start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                end = mid;

            }else{
                start = mid+1;
            }
        }
        return start;


    }

    public static int asscen(int[] arr ,int end,int target){
        int start = 0;
        end = arr.length-1;
        while (start<=end){
            int mid = start+(end-start)/2;
            if(target<arr[mid]){
                end = mid-1;
            } else if (target>arr[mid]) {
                start = mid+1;

            }else{
                return mid;
            }


        }
        return -1;
    }

    public static int descen(int[] arr, int start,int end,int target){
        while (start<=end){
            int mid = start+(end-start)/2;
            if(target<arr[mid]){
                start = mid+1;
            } else if (target>arr[mid]) {
                end = mid-1;

            }else{
                return mid;
            }
        }
        return -1;
    }
}
