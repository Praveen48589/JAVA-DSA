//write the program to remove the occurrence of char ch from the string ::
//note >> concatenation of the string complexity is O(N) :: but adding of the two numbers time complexity is constant ::

import java.util.*;
public class problem_str_16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the string : ");
        String str = sc.nextLine();
        System.out.print("enter the character of the string : ");
        char ch = sc.next().charAt(0); // take  the input ::
        find(str, 0,ch);
        //System.out.println(ans);

    }
    public static void find(String str , int idx,char ch){
        if(idx > str.length()-1){
            return;
        }
        if(str.charAt(idx) != ch){
            System.out.print(str.charAt(idx));
        }
        find(str,idx+1,ch);


    }
}
