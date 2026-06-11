import java.util.*;
public class BalncedBrackets {
    public static boolean Isbalanced(String str){
        Stack<Character> st = new Stack<>();
        int n = str.length();
        for(int i = 0;i<n;i++){
            char ch = str.charAt(i);
            if(ch == '('){
                st.push(ch);
            }
            else{//")"
                if(st.size()==0) return false;
                if(st.peek()=='(') st.pop();
            }
        }
        if(st.size()>0)return false;
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the string : ");
        String str = sc.nextLine();
        System.out.println(Isbalanced(str));
    }
}
