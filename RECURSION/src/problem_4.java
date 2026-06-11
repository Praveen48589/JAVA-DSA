//write the program to fabonacci series and find out the value of the n is index of the fabonacci series re turn the ans of the n index;
// time complexity of this code is O(n) = O(c), c = constant ; all this in the function is constant ::
// space complexity of this code is O(n) :: >> because this total depend on how many stack is used ::
import java.util.*;
public class problem_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number : ");
        int n = sc.nextInt();
        int ans = fabonacci(n);
        //System.out.println(ans);//>>this is for index value ::
        for(int i =0;i<=n;i++){
            System.out.println(fabonacci(i));//>> this is for print the fabonacci series 0 to n ::
        }
    }

    public static int fabonacci(int n){

        if(n==0 || n==1){
            return n;
        }
        int fabo1 = fabonacci(n-1);
        int fabo2 = fabonacci(n-2);
        return fabo1 + fabo2;

    }
}
