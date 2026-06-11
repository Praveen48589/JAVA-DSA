package BASICSS;
public class practice {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

     public static class linkedlist{
        Node head = null;
        Node tail = null;

        // void insertAtEnd(int val){
        //     Node temp = new Node(val);
        //     if(head == null){
        //         head = temp;
        //     }
        //     else{
        //         tail.next = temp;
        //     }
        //     tail = temp;
        // }

        void inserAtHead(int val){
            Node temp = new Node(val);
            if(head == null){
                head = temp;
            }
            else{
                temp.next = head;
                head = temp;
            }
            tail = temp;
        }

        void display(){
            Node temp = head;
            while (temp != null) {{
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
                
            }
        }

        void inserAtIndex(int idx, int val){
            Node t = new Node(val);
            Node temp = head;
            for(int i =1;i<=idx-1;i++){
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
            
        }
        // int length(){
        //     Node temp = head;
        //     int count = 0;
        //     while (temp != null) {
        //         count++;
        //         temp = temp.next;
                
        //     }
        //     return count;
        // }
       
    }
    public static void main(String[] args) {
        linkedlist ll = new linkedlist();
        // ll.insertAtEnd(4);
        // ll.insertAtEnd(8);
        // ll.insertAtEnd(12);
        // ll.display();
        // System.out.println();
        // System.out.println(ll.length());
        ll.inserAtHead(12);
        ll.inserAtHead(24);
        ll.inserAtHead(36);
        ll.inserAtHead(48);
        ll.inserAtIndex(3,4);
        ll.display();


        

        
    }
    
}
