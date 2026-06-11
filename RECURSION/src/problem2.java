//write the natural number from n to 1 ::

import java.util.*;
public class problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printnatural(n);
    }

    public static void printnatural(int n){
        if(n==1){
            System.out.println(n); //>> this is called base case     // in this case if i am not written if condition .so stack overflow will be done::>>infinite recursion :<haulting condition >
            return;
        }
        System.out.println(n);//>> self work
        printnatural(n-1);//>> 1,2,3,n-1:<<this is called sub problem ::
    }
}
