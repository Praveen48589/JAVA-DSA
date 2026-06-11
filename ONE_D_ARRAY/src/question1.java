//write the program to find the two numbers their sum is equal to the target element ::

public class question1 {
    public static void main(String[] args) {
        int[] arr = {1,3,5,6,4,2,9};
        int target = 12;
        for(int i =0;i< arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    System.out.println(arr[i]+" , "+arr[j]);
                }
            }
            System.out.println();
        }
    }
}
