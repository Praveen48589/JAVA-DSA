// write the program to check number is even or odd by the bitwise operators::

import java.util.*;
public class number_system3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int binary = sc.nextInt();//4
        int check = binary&1;//0100 & 0001 == 0000
        if(check ==0){
            System.out.println("even");
        }else{
            System.out.println("odd");
        }


    }
}
