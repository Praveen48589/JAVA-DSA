//write the program to print multiple of number num , k times ::<12,36,48><k = 3>> ::
import java.util.*;
public class problem_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number : ");
        int num = sc.nextInt();
        System.out.print("enter the k times :");
        int k = sc.nextInt();
        multiple(num,k);
    }
    public static void multiple(int num, int k) {
        if (k ==0) {
            return;
        }
        //System.out.println(num*k);// if you want reverse order of the multiple like k =5 , 60,48,36>> print first >>
        multiple(num,k-1);
        System.out.println(num*k); //12,24,36,48,60 ::


    }
}

