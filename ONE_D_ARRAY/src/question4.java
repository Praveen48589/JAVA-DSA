//write the program to find out the second highest element in the array ::

public class question4 {
    public static void main(String[] args) {
        int[] arr = {2,4,56,34};
        int largest = arr[0];
        int index = 0;
        for(int i =0;i<arr.length;i++){
            if(arr[i]>largest){
                largest = arr[i];
                index = i;

            }
        }


        arr[index] = -1;// replace the highest value with -1 ,so remaining highest value is second highest value of the array ::
        int second = arr[0];
        for(int i =0;i<arr.length;i++){
            if(arr[i]>second){
                second = arr[i];
            }
        }

        System.out.println(second);

    }
}
