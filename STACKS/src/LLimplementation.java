public class LLimplementation {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
        }
    }

    public static class LLStack{
        private int size = 0;
        private Node head = null;
        void push(int x){
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;

        }
        int pop(){
            if(head == null){
                System.out.println("Stack is empty : ");
                return -1;
            }
            int x = head.val;
            head = head.next;
            return x;
        }
        int peek(){
            if(head == null){
                System.out.println("Stack is empty :");
                return -1;
            }
            return head.val;
        }
        boolean isEmpty(){
            if(size == 0) return true;
            else return false;
        }
        void reverseREC(Node h){
            if(h == null) return;
            reverseREC(h.next);
            System.out.print(h.val+" ");
        }
        void display(){
            reverseREC(head);
            System.out.println();
        }
        int size (){
            return size;
        }
    }
    public static void main(String[] args) {
        LLStack st = new LLStack();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.display();
        System.out.println();
        System.out.println("size is : "+st.size());
        st.pop();
        st.display();

    }
}
