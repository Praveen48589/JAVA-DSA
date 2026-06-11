//IN SELECTION SORT FIRST OF ALL WE FIND OUT THE SMALLEST VALUE FOT INCREASING SORT ::
// is selection sort is stable >> answer is no , because it change the index of the array ::
// is it in place algorithm >> answer is >> yes>>, because it is not get extra space ::

public class PROBLEM_1 {
    public static void main(String[] args) {
        int[] arr = {7,6,5,10,4,1};
        find(arr);
        for(int i =0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }

    public static void find(int[] arr){
        int n = arr.length;
        for(int i = 0;i<n-1;i++){//we are run this loop to n-1 because last value of the array remain sorted ::
            int min_index = i;
            for(int j =i+1;j<n;j++){g
                if(arr[j]<arr[min_index ]){//by this loop we are find out the minimum element from the array ::
                        min_index = j;   // for decreasing sorting we are change this sign with >
                }
            }
            int temp = arr[i];
            arr[i] = arr[min_index];//swap the minimum element find out by second loop ::
            arr[min_index] = temp;
        }
    }
}
