package LINKED_LIST;

import BASICSS.BASICSS;

public class NthNodeFromLast {
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
        }

    }

//    public static Node get(Node head, int idx){
//        int count = 0;
//        Node temp = head;
//        while (temp!=null){
//            count++;
//            temp = temp.next;
//        }
//        temp = head;
//        int x = count-idx+1;
//        for(int i =1;i<=x-1;i++){
//            temp = temp.next;
//        }
//        return temp;


//    }
    public static Node get(Node head , int idx){// using fst nad slow pointer ::
        Node slow = head;
        Node fast = head;
        for(int i =1;i<=idx;i++){
            fast = fast.next;
        }
        while (fast != null){
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }




    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(3);
        Node c = new Node(9);
        Node d = new Node(8);
        Node e = new Node(16);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;


        Node find = get(a,2);
        System.out.println(find.data);




    }
}
