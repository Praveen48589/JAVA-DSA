// write the program to given number p and q and find the p^q , p = 2, q = 3, ans = 8 ::
import java.util.*;
public class problem_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number p : ");
        int p = sc.nextInt();
        System.out.print("enter the number q :");
        int q = sc.nextInt();
        int answer = sum_digit(p,q);
        System.out.println(answer);
    }

    public static int sum_digit(int p, int q) {
        if (q == 0) {
            return 1;
        }
        int ans = p * sum_digit(p,q-1);
        return ans;
    }
}

