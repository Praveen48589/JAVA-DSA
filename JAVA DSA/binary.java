import java.util.*;
public class binary {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        int length = sc.nextInt();
        int target = sc.nextInt();
        int[] arr = new int[length];
        for (int i =0;i<length;i++){
            arr[i] = sc.nextInt();
        }
        int start = 0;
        int end = length -1;
        if(start<=end){
            while(start<=end){
                int mid = start +(end-start)/2;
                if(target < arr[mid]){
                    end = mid-1;
                }else if(target>arr[mid]){
                    start=mid+1;
                }else {
                    System.out.println(mid);
                    break;

                }
            }

        }

        else{
            System.out.println("-1");
        }
    }
}