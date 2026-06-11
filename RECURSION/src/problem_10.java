// write the program for the gcd of the number like << 12 ,6 << 6 >> ::
// write program for the lcm also ::

import java.util.*;
public class problem_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the x : ");
        int x = sc.nextInt();
        System.out.print("enter the y : ");
        int y = sc.nextInt();
        System.out.println(gcd(x,y));//>> return the gcd ::
        System.out.println("lcm is "+(x*y)/gcd(x,y));//>> .it is return lcm < formula of the lcm is << lcm = (x*y)/gcd >>


    }

    public static int gcd(int x ,int y){
        while (x%y != 0){
            int rem = x%y;                  // in this code we are use simple approach ::
            x = y;
            y = rem;
        }
        return y;
    }
    public  static int gcd1(int x , int y){
        if(y == 0){
            return x;                       // in this code done by recursion approach :: (euclid,s algorithm ) ::
        }
        return gcd1(y,x%y);
    }

}