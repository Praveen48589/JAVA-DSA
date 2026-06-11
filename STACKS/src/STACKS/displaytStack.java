package STACKS;
import java.util.Stack;

public class displaytStack {
//    public static void displayREVERSERec(Stack<Integer> s){
//        if(s.size() == 0)return;
//        int top = s.pop();
//        System.out.print(top+" ");
//        displayREVERSERec(s);
//         s.push(top);
//    }
    public static void pushAtbottom(Stack<Integer> st, int x){
            if(st.size()==0){
                st.push(x);
                return;
            }
            int top = st.pop();
            pushAtbottom(st,x);
            st.push(top);
        }
        public static void REVERSERec(Stack<Integer> st){
            if(st.size()==1)return;
            int top = st.pop();
            REVERSERec(st);
            pushAtbottom(st,top);

        }
        public static void main(String[] args) {
            Stack<Integer> st = new Stack<>();
            st.push(1);
            st.push(2);
            st.push(3);
            System.out.println(st);
            REVERSERec(st);
            System.out.println(st);

//        int n = st.size();
//        int[] arr = new int[n];
//        for(int i = n -1;i>=0;i--){
//            arr[i] = st.pop();
//        }
//        for(int i = 0;i<n;i++){
//            System.out.print(arr[i]+ " " );
//            st.push(arr[i]);
//        }



    }
}
