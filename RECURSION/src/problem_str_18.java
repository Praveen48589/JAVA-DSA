//write the program to check it is a palindrome or not ::
//hint >> idx start with 0 and n with length-1 for a palindrome both are equal ,last index value is equal to the first index value ::
import java.util.*;
public class problem_str_18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the string : ");
        String str = sc.nextLine();
        int n = str.length()-1;
        boolean ans = find(str, 0,n);
        if(ans){
            System.out.println("it is palindrome : ");
        }else{
            System.out.println("it is not a palindrome : ");
        }
    }
    public static boolean find(String str , int idx,int n){
        if(idx >= n) {  // idx value always greater than or equal to the n
            return true;
        }
        return (str.charAt(idx) == str.charAt(n) && find(str,idx+1,n-1));// we are use and operator means in both condition if any condition will be false answer will be false ::
    }   // it s not equal so is return the false value
}
