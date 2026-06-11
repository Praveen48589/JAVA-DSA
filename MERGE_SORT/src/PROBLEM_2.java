/*write the program for merge sort ::
{
   step : 1 >> divide the array in two subarray  by the mid-element ::
   step : 2 >> sorted the left half and right half ::
   step : 3 >> and merge it

 */



public class PROBLEM_2 {
    public static void main(String[] args) {
        int[] arr = {9,4,7,2,8,1};
        int n = arr.length-1;
        find(arr,0,n);
        for(int val : arr){
            System.out.println(val);
        }
    }

    public static void merge(int[] arr ,int start ,int mid , int end){
        int n1 = mid-start+1;//we are add one because we are know that length always bigger by one unit ::
        int n2 = end-mid;
        int[] left = new int[n1];
        int[] right = new int[n2];
        int i,j,k;
        for(i =0;i<n1;i++) left[i] = arr[start+i];// store left element given by merge call ::
        for(j = 0;j<n2;j++) right[j] = arr[mid+1+j];// it stores right side element ::
        i =0;
        j =0;
        k =start;
        while (i<n1 && j<n2){
            if(left[i] < right[j]){
                arr[k++] = left[i++];//if left side value is smaller than right side  and store it in new array with k ::
            }else{
                arr[k++] = right[j++];// if right side value smaller than left side value and store in the the new array with k :::
            }
        }
        while (i<n1){
            arr[k++] = left[i++];//if only left side element is existed , but right element is not exist ::
        }
        while (j<n2){
            arr[k++] = right[j++];//if only right side element is existed , but left element is not exist ::
        }
    }

    public static void find(int[] arr , int start , int end ){
        if(start >= end){
            return;
        }
        int mid = (end+start)/2;
        find(arr, start,mid);
        find(arr, mid+1, end);
        merge(arr,start ,mid,end);// this call contain all sorted array at the last ::
    }
}