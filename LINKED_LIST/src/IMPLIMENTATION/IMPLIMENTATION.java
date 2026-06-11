package IMPLIMENTATION;
public class IMPLIMENTATION {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    public static class insert_linked_list{
        Node head = null;
        Node tail = null;
        void insertAtTail(int val){// insert at tail ::
            Node temp = new Node(val);
            if(head == null){
                head = temp;
            }else{
                tail.next = temp;
            }
            tail = temp;
        }

        void insertAtHead(int val){// insert at head ::
            Node temp = new Node(val);
            if(head == null){
                head = tail = temp;
            }else {
                temp.next = head;
                head = temp;
            }


        }

        void insertAt(int idx ,int val){
            Node t = new Node(val);
            Node temp = head;
            if(idx == size()){// this use for suppose you want insert the value at last index and tail will be equal to that value ::
                insertAtTail(val);
                return;
            }
            else if(idx == 0){
                insertAtHead(val);
                return;
            } else if (idx<0 || idx > size()) {
                System.out.println("invalid index ");

            }
            for(int i =1;i<=idx-1;i++){
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
        }

        int getAt(int idx){
            Node  temp = head;
            for (int i =1;i<=idx;i++){
                temp = temp.next;
            }
            return temp.data;
        }

        void deleteAt(int idx){
            if(idx==0){
                head = head.next;
                return;
            }
            Node temp = head;
            for(int i = 1; i<= idx -1; i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
            tail = temp;
        }

        void display(){
            Node temp = head;
            while (temp!=null){
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
        }
        int size(){
            int count = 0;
            Node temp = head;
            while (temp!=null){
                count++;
                temp = temp.next;
            }
            return count;
        }

    }
    public static void main(String[] args) {
        insert_linked_list ll = new insert_linked_list();
        ll.insertAtTail(4);
        ll.insertAtTail(5);// insert the value at tail means last of the linked list ::
        ll.insertAtTail(7);
        //ll.display();
        //System.out.println();
        //System.out.println(ll.size());// length of the linked list ::

        ll.insertAtHead(12);// insert at starting of linked list
        ll.insertAtHead(45);

       // ll.insertAt(3,10); // insert at 10 at index 3 ::
        ll.insertAt(5,10);// insert at last index of the linked list ::
        ll.insertAt(0,100);// insert the element at index zero ::
        //System.out.println(ll.tail.data);
        //System.out.println(ll.head.data);

        ll.display();
        //System.out.println(ll.getAt(1));//at index 1, 45 will be present there
//        ll.deleteAt(4);
//        ll.display();
//        System.out.println();
//        System.out.println(ll.size());
    }
}
