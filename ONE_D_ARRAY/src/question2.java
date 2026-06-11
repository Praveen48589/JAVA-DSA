// write the program to find out the triplet,s in array and  their sum is equal to the target element ::

public class question2 {
    public static void main(String[] args) {
        int[] arr = {1,5,4,3,6,7,9,8};
        int target = 12;
        for(int i =0;i<arr.length;i++){
            for(int j = i+1;j< arr.length;j++){
                for(int k =j+1;k<arr.length;k++){
                    if(arr[i]+arr[j]+arr[k]==target){
                        System.out.println(arr[i]+" , "+arr[j]+" , "+arr[k]);
                    }
                }
            }
        }
    }
}
