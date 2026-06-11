package STACKS;
import java.util.*;

public class InsertAtIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        int idx = 7;
        int val = 12;
        Stack<Integer> temp = new Stack<>();
        while (st.size()>idx){
            temp.push(st.pop());
        }
        st.push(val);
        while (temp.size()>0){
            st.push(temp.pop());
        }
        System.out.println(st);


    }
}
