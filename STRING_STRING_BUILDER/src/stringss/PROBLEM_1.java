//write the program for substring of the string ::

package stringss;
import java.util.*;
public class PROBLEM_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "abcd";
        for(int i =0;i<str.length();i++){
            for(int j =i+1;j<str.length()+1;j++){
                System.out.println(str.substring(i,j));
            }
        }
    }

}
