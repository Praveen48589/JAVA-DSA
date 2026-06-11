public class INTRO {
    public static void main(String[] args) {
        int[] arr = {23,11,26,10,2};
        int n= arr.length;
        rec_sel(arr,0,n);
        for(int val : arr){
            System.out.println(val);
        }
    }

    public static void rec_sel(int[] arr ,int i, int n){
        if(i==n)return;
        int j =i;
        while (j>0 && arr[j-1] > arr[j]){
            int temp = arr[j-1];
            arr[j-1] = arr[j];
            arr[j] = temp;
            j--;

        }
        rec_sel(arr,i+1,n);
    }
}
