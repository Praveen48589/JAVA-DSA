//write the program to reverse the string ::

import java.util.*;
public class problem_str_17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the string : ");
        String str = sc.nextLine();
        String ans = find(str, 0);
        System.out.println(ans);

    }
    public static String find(String str , int idx){
        if(idx > str.length()-1){// you can change this condition with idx == str.length()
            return "";
        }
        String small = find(str,idx+1);
        return small + str.charAt(idx); // at this point small hold empty string and str.char(idx) hold last value of the string add  so on :: 



    }
}
