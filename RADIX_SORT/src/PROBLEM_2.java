// in this code for radix sort algorithm
// radix sort algorithm work on comare single digit of the number like 123,456>> so first of all we are compare last digits >> 3 and 6.....so on ::

public class PROBLEM_2 {
    public static void main(String[] args) {
        int[] arr = {123,645,4,6,445};
        radix_sort(arr);
        for(int val : arr){
            System.out.println(val);
        }
    }
    public static int max_element(int[] arr){
        int max = arr[0];
        for(int i =0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }

    public static void count_sort(int[] arr,int place){
        int n = arr.length;
        int[] original = new int[n];
        int[] count = new int[10];
        for(int i =0;i<arr.length;i++){
            count[(arr[i]/place)%10]++;
        }
        for(int i =1;i<count.length;i++){
            count[i] += count[i-1];
        }

        for(int i = n-1;i>=0;i--){
            int index =  count[(arr[i]/place)%10]-1;
            original[index] = arr[i];
            count[(arr[i]/place)%10]--;
        }
        for(int i =0 ;i<n;i++){
            arr[i] = original[i];
        }
    }

    public static void radix_sort(int[] arr){
        int max = max_element(arr);
        for(int i=1; max/i>0; i*=10){// in this loop to calculate 1,10,100,
            count_sort(arr,i);

        }

    }
}
