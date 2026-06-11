//sort the array by the quick sort algorithm ::
// it is not stable ::

public class problem_1 {
    public static void main(String[] args) {
        int[] arr = {7,5,3,9,4,1};
        quick_sort(arr, 0, arr.length-1);
        for(int val : arr){
            System.out.println(val);
        }
    }

    public static int partition(int[] arr, int start , int end ){ // end = array.length-1::
        int pivot = arr[start];
        int count = 0;
        for(int i = start+1;i<=end;i++){
            if(arr[i] < pivot){
                count++;
            }
        }
        int pivotIndex = start+count;
        swap(arr,start,pivotIndex);
        int i = start,j=end;
        while (i<pivotIndex && j>pivotIndex){
            while (arr[i] <= pivot) i++;
            while (arr[j] > pivot) j--;
            if(i<pivotIndex && j >pivotIndex){
                swap(arr,i,j);
                i++;
                j--;
            }
        }
        return pivotIndex;
    }

    public static void quick_sort(int[] arr ,int start,int end){
        if(start>=end){
            return;
        }
        int pi = partition(arr,start,end);
        quick_sort(arr,start,pi-1);
        quick_sort(arr,pi+1,end);
    }

    public static void swap(int[] arr, int x ,int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }
}
