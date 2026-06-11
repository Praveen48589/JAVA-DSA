import java.util.*;
public class BINARY_SEARCH {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the length :");
        int length = sc.nextInt();
        System.out.print("enter the target value :: ");
        int target = sc.nextInt();
        int[] myarr = new int[length];
        for(int i=0;i<length;i++){
            myarr[i] = sc.nextInt();
        }
        for(int i =0;i<length;i++){
            if(myarr[i]==target){
                System.out.println("at index ::"+i);
            }
        }

    }

}
