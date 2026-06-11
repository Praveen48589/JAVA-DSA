//write the program all even value in starting and odd value last

public class pointer3 {
    public static void main(String[] args) {
        int[] arr= {1,2,3,4,5,6,7};
        int[] result = pointer(arr);
        for(int i =0;i<result.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static int[] pointer(int[] arr){
        int left = 0;
        int right = arr.length-1;
        while(left<right){
            if(arr[left]%2!=0 && arr[right]%2 == 0){
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
            if(arr[left]%2==0){
                left++;
            }if(arr[right]!=0){
                right--;
            }
        }
        return arr;
    }
}