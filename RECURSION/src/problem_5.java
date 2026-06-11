// write the program to find sum of the digits if an n number :>>> 123 >> 6 ::
import java.util.*;
public class problem_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number : ");
        int n = sc.nextInt();
        int ans = sum_digit(n);
        System.out.println(ans);
    }

    public static int sum_digit(int n){
        if(n==0){
            return n;
        }
        int digit = n%10;
        int sum = sum_digit(n/10)+digit;
        return sum;
    }
}
