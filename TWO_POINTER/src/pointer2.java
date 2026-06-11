//write the program sort the array by two pointers ::

public class pointer2 {
    public static void main(String[] args) {
        int[] arr= {1,0,1,0,1,0,1,0,1,0};
        int[] result = pointer(arr);
        for(int i =0;i<result.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static int[] pointer(int[] arr){
        int left = 0;
        int right = arr.length-1;
        while (left<right){
            if(arr[left]==1 && arr[right]==0){
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;

            }
            if(arr[left]==0){
                left++;
            }if(arr[right]==1){
                right--;
            }
        }
        return arr;

    }
}
