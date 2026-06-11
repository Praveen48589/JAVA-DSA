// write the program to sort the already sorted array but except two elements with in linear time complexity ::

public class PROBLEM_1 {
    public static void main(String[] args) {
        int[] nums = {10,5,6,7,8,9,3};
        sort_array(nums);
        for(int val:nums){
            System.out.println(val);
        }
    }

    public static void sort_array(int[] arr){
        int n = arr.length;
        int x = -1,y=-1;
        for(int i = 1;i< arr.length;i++){
            if(arr[i-1]>arr[i]){
                if(x==-1){
                    x = i-1;//at this index array not sorted
                }else{
                    y = i;// at this index array is not sorted
                }
            }
        }
        int temp = arr[x];
        arr[x] = arr[y];// after the loop complete you exchange their values ::
        arr[y] = temp;
    }
}
