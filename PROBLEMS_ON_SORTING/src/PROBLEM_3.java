//write the program for arrange 0,1,2 in ascending order ::

public class PROBLEM_3 {
    public static void main(String[] args) {
        int[] arr = {1,1,1,0,2,1,0,1};
        sort012(arr);
        for (int val : arr){
            System.out.println(val);
        }
    }
    public static void swap(int[] arr,int x , int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }
    public static void sort012(int[] arr){
        int low = 0,mid = 0,high = arr.length-1;
        while (mid<=high){
            if(arr[mid] == 0){
                swap(arr,mid,low);
                mid++;
                low++;
            } else if (arr[mid]==1) {
                mid++;
            }else{
                swap(arr,mid,high);
                high--;
            }
        }
    }
}
