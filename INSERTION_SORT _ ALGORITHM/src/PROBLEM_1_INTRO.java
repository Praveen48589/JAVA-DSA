//let assume  zero index is sorted array and compare them from every next element in the array ::
// in worst case time complexity is n^2 ::
// in best case time complexity is N ::
// it is a stable algorithm ::

public class PROBLEM_1_INTRO {
    public static void main(String[] args) {
        int[] arr = {7,9,5,3,1};
        find(arr);
        for(int val : arr){
            System.out.println(val);
        }
    }


//    public static void find(int[] arr){
//        int n = arr.length;
//        for(int i =1;i<n;i++){
//            for(int j = i;j>0;j--){
//                if(arr[j]<arr[j-1]){
//                    int temp = arr[j];
//                    arr[j] = arr[j-1];
//                    arr[j-1] = temp;
//                }
//            }
//        }
//    }


// alternate approach for same code at above code ::

    public static void find(int[] arr){
        int n = arr.length;
        for(int i =1;i<n;i++){// we are start this loop from one : because we let assume that at 0 index we are take a value is already sorted and compare in the next loop ::
            int j =i;
            while (j>0 && arr[j]<arr[j-1]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
            }
        }
    }

}
