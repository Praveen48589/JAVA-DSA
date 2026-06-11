//write the program to find out the factorial of the number n;

import java.util.*;
public class problem_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number : ");
        int n = sc.nextInt();
        int fact = printfactorial(n);
        System.out.println(fact);
    }

    public static int printfactorial(int n){
        if(n==1){
            return 1;
        }
        int fact = n * printfactorial(n-1);
        return fact;

    }
}
