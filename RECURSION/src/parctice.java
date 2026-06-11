import java.util.*;
public class parctice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the string : ");
        String str = sc.nextLine();
        ArrayList<String> ans = find(str);
        System.out.println(ans);
    }

    public static ArrayList<String> find(String str){
        ArrayList<String> ans = new ArrayList<>();
        if(str.length() == 0){
            ans.add("");
            return ans;
        }
        char ch = str.charAt(0);
        ArrayList<String> newsmall = find(str.substring(1));
        for(String ss : newsmall){
            ans.add(ss);
            ans.add(ch+ss);
        }
        return ans;

    }




}
