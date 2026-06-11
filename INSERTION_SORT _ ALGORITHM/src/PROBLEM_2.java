//In this problem all zeros shift on last index of the array without disturbing another element sequence ::

public class PROBLEM_2 {
    public static void main(String[] args) {
        int[] arr = {0,5,0,3,4,2,89,0,67};  // answer >> 5 3 4 2 89 67 0 0 0 ::
        find(arr);
        for(int val : arr){
            System.out.println(val);
        }
    }

    public static void find(int[] arr){
        int n = arr.length;
        for(int i = 0;i<n-1;i++){
            for(int j = n-1;j>0;j--){
                if(arr[j-1] == 0){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
            }
        }
    }
}
