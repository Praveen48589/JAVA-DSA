package STACKS;
import java.util.Stack;

public class BasicsOfStacks {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        System.out.println(st.isEmpty());// true
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st.isEmpty());// false
        System.out.println(st.peek()); // top most element access :
        System.out.println(st);
        st.pop();//remove the top most element ::{5}>> remove
        System.out.println(st);//[1,2,3,4]
        System.out.println(st.size());// size of stack
    }
}
