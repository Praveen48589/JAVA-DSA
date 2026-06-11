// write the program to convert decimal into binary number system::

import java.util.*;
public class number_system2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int binary = sc.nextInt();
        int ans =0;
        int mult = 1;
        while (binary>0){
            int digit = binary%2;
            ans += digit*mult;
            mult *= 10;
            binary/=2;
        }

        System.out.println(ans);


    }
}
