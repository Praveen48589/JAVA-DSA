
public class INTRO {
    public static void main(String[] args) {
        int[] arr = {23,56,12,11,9};
        int n = arr.length;

        bubblerec(arr,n);
        for(int val : arr){
            System.out.println(val);
        }
    }

    public static void bubblerec(int[] arr , int n){
        if(n==1) return;
        for(int i =0;i<n-1;i++){
            if(arr[i]>arr[i+1]){
                int temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
            }
        }
        bubblerec(arr,n-1);
    }
}

