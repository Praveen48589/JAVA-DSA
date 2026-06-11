// write the program to convert binary into decimal number system::

import java.util.*;
public class number_system1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int binary = sc.nextInt();
        int ans =0;
        int pw = 1;
        while (binary>0){
            int digit = binary%10;
            ans = ans+(digit*pw);
            binary/=10;
            pw = pw*2;
        }
        System.out.println(ans);


    }
}
