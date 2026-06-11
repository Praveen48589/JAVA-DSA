//sorted the array by help of count sort ::
// this algorithm best for small no of operation like given range is (1 to 5) and (1 to 8) ....not for(1 to 10^9) else::

public class PROBLEM_1 {
    public static void main(String[] args) {
        int[] arr = {4,3,4,2,1,5};
        count_sort(arr);
        for(int val : arr){
            System.out.println(val);
        }
    }
    public static int max_element(int[] arr){
        int max = arr[0];
        for(int i =0;i< arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }
//
//    public static void count_sort(int [] arr){
//        int max = max_element(arr);
//        int[] count = new int[max+1];
//        for(int i =0;i< arr.length;i++){//frequency array ::
//            count[arr[i]]++;
//        }
//        int k = 0;
//        for(int i =0;i<count.length;i++){
//            for(int j=0;j<count[i];j++){
//                arr[k] = i;
//                k++;
//            }
//        }
//    }

    // alternate approach for better stability ::<that means those value in that index they remain at that own index :: {1,2,3,2} >> first 2 is remain at index 1 and second 2 ia at index 3 ::
    public static void count_sort(int[] arr){
        int max = max_element(arr);
        int[] count = new int[max+1];
        int n= arr.length;
        int[] output = new int[n];
        for(int i =0;i<arr.length;i++){//frequency of the array::
            count[arr[i]]++;
        }
        for(int i=1;i< count.length;i++){//prefix sum of the frequency array ::
            count[i] += count[i-1];
        }
        for(int i =n-1;i>=0;i--){
            int idx = count[arr[i]]-1;//comapare the last index value of the original array from frequency array and subtracted by one ::
            output[idx] = arr[i];
            count[arr[i]]--;
        }
        for(int i =0;i<n;i++){
            arr[i] = output[i];//copy the output array in the arr ::
        }
    }
}
