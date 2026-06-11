package BASICSS;

public class BASICSS {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static void get(Node head , int val){
        Node temp = new Node(val);
        Node t = head;
        while (t.next != null){
            t = t.next;
        }
        t.next = temp;

    }
//    public static void display(Node head){// print the linked list by function :
//        Node temp = head;
//        while (temp != null){
//            System.out.print(temp.data + " ");
//            temp = temp.next;
//        }
//    }

    public static void display(Node head){// print the linked list by the recursion ::
        if(head == null) return;
        System.out.print(head.data+" ");
        display(head.next);
    }

    public static int length(Node head){// calculate the length of the linked list ::
        int count = 0;
        while (head!=null){
            count++;
            head = head.next;
        }
        return count;
    }

    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(3);
        Node c = new Node(9);
        Node d = new Node(8);
        Node e = new Node(16);
        //System.out.println(a.data);// 5
        a.next = b;//5 >- 3 5 linked with address of the next element 3 ::
        //System.out.println(a.next);// print adddr of the element 3 :
        //System.out.println(a.next.data);// print 3 with their addr store in a.next ::
        b.next = c;
        c.next = d;
        d.next = e;
        //System.out.println(a.next.next.next.next.data);// ans = 16

        //using while loop for print the linked list::

//        Node temp = a;
//        while (temp != null){// if you don.t know the size of the linked list :: last element have null address of nxt element ::
//            System.out.println(temp.data);
//            temp = temp.next;
//        }
        //display(a);// function call :
//        int length = length(a);
//        System.out.println(length);
        get(a,87);
        display(a);




    }
}
