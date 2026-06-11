package STACKS;
import java.util.*;

public class moveStackVal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        //System.out.print("enter the number of elements : ");
//        int n = sc.nextInt();
//        for (int i = 1;i<=n;i++){// take input of element and push in the stacks ::
//            int x = sc.nextInt();
//            st.push(x);
//
//        }
//        System.out.println(st);
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);

        Stack<Integer> rt = new Stack<>();
        System.out.println(st);
        while (st.size()>0){
            int x = st.peek();
            rt.push(x);
            //rt.push(st.pop());// it also reverse stack::
            st.pop();
        }
        System.out.println(rt);
        Stack<Integer> gt = new Stack<>();
        while (rt.size()>0){
            gt.push(rt.pop());
        }
        System.out.println(gt);// copy of st element in gt by reverse in rt ::
    }
}
