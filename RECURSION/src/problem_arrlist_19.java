// write the program find out the subsequence of the given string :: subsequence >> abc  = abc,ab,c,bc.....including empty string
//total no of the subsequence is 2^no.of char in string like >> abc >> 2^3 == 8 subsequence >>

import java.util.*;
public class                                                                                                                                    problem_arrlist_19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the string : ");
        String str = sc.nextLine();
        ArrayList<String> ans = find(str);
        for(String ss : ans){
            System.out.println(ss);
        }
    }

    public static ArrayList<String> find(String str){
        ArrayList<String> ans = new ArrayList<>();
        if(str.length() == 0){
            ans.add("");
            return ans;
        }
        char ch = str.charAt(0);

        ArrayList<String> newchar = find(str.substring(1));
        for(String ss : newchar){
            ans.add(ss);
            ans.add(ch + ss);
        }
        return ans;
    }

}
