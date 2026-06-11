public class pointer4 {
    public static void main(String[] args) {
        int[] arr= {-10,-4,1,2,3,4,5,6,7};
        int[] ans = pointer(arr);
        for(int i =0;i<ans.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static int[] pointer(int[] arr){
        int[] ans = new int[arr.length];
        int left = 0;
        int right = arr.length-1;
        int k =0;
        while (left<=right){
            if(Math.abs(arr[left])>Math.abs(arr[right])){
                ans[k++] = arr[left]*arr[left];
                left++;
            }
            else{
                ans[k++] = arr[right]*arr[right];
                right--;
            }
        }
        return ans  ;


    }
}
