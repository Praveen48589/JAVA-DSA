// write the program to check it is sorted or unsorted array::

public class question4 {
    public static void main(String[] args) {
        boolean check = true;
        int[] arr = {1,2,3,4,5,6};
        for(int i=0;i< arr.length-1;i++){
            if(arr[i]<arr[i+1]){
                check = true;
            }else{
                check = false;
                break;
            }
        }
        if(check){
            System.out.println("it is a sorted array ");
        }else {
            System.out.println("it is not a sorted array");
        }
    }
}
