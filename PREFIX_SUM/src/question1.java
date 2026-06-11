//write the program for prefix sum of the given array : ex ;; {1,2,3} == {1,3,6},prefix sum

public class question1 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        for(int i =1;i< arr.length;i++){
            arr[i] = arr[i-1]+arr[i];

        }

        for(int i =0;i< arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
