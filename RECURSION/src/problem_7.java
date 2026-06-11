//alternate method of the problem 6
// p^q = p^q/2 + p^q/2 :: in this method time complexity is O(log(q)) it is much better then problem 6 :: that have O(q) time complexity ::

import java.util.*;
public class problem_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number p : ");
        int p = sc.nextInt();
        System.out.print("enter the number q :");
        int q = sc.nextInt();
        int answer = power(p,q);
        System.out.println(answer);
    }

    public static int power(int p, int q) {
        if (q == 0) {
            return 1;
        }
        int pow = power(p,q/2);
        if(q%2==0){
            int ans = pow*pow;
            return ans;
        }
        else{
            int ans = p*pow*pow;
            return ans;
        }
    }
}

