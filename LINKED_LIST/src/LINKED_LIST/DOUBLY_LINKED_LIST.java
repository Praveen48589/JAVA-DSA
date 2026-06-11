package LINKED_LIST;

public class DOUBLY_LINKED_LIST {
    public static class Node{
        int val;
        Node next;
        Node prev;
        Node(int val){
            this.val = val;
        }
    }
//    public static Node inserAtHead(Node head , int x){//insertion at head by 35 ::
//        Node t = new Node(x);
//        t.next = head;
//        head.prev = t;
//        return t;
//    }

    public static void display(Node head){
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }


//    public static void displayRev(Node tail){// reverse link list ::
//        Node temp = tail;
//        while (temp!=null){
//            System.out.print(temp.val+" ");
//            temp = temp.prev;
//        }
//    }

//    public static void insertAttail(Node head , int x){// add 90 at tail ::
//        Node temp = head;
//        while (temp.next != null){
//            temp = temp.next;
//        }
//        Node t = new Node(x);
//        temp.next = t;
//        t.prev = temp;
//    }

//    public static void display2(Node random){// you can access the whole linked list by any value ::
//        Node temp = random;
//        while (temp.prev != null){ //to set given value at head ::
//            temp = temp.prev;
//        }
//
//        while (temp!=null){
//            System.out.print(temp.val +" ");
//            temp = temp.next;
//        }
    public static void insert(Node head , int idx , int val){
        Node r = head;
        Node t = new Node(val);

        for(int i =1;i<=idx-1;i++){
            r = r.next;
        }
        Node s = r.next;
        r.next = t;
        t.prev = r;
        t.next = s;
        s.prev = t;

    }

    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(10);
        Node c = new Node(15);
        Node d = new Node(20);
        a.prev = null;
        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = null;
        insert(a,3,100);
        display(a);
//        display(a);
//        System.out.println();
//        displayRev(d);
//        System.out.println();
//        display2(c);
//        Node new_head = inserAtHead(a,35);
//        display(new_head);
//        display(a);
//        System.out.println();
//        insertAttail(a,90);
//        display(a);
    }
}
