//write the program to rotate the array k times , remember 0<k>n;

public class question8 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        int k =1;
        int[] res = result(arr,k);
        for(int i =0;i< res.length;i++){
            System.out.println(res[i]);
        }
    }
    public static int[] result(int[] arr , int k){
        int n = arr.length;
        k = k%n;
        int[] ans = new int[n];
        int j =0;
        for(int i =n-k;i<n;i++){
            ans[j++] = arr[i];
        }
        for(int i =0;i<n-k;i++){
            ans[j++] = arr[i];
        }
        return ans;
    }
}
