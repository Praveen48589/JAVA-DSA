import java.util.*;

public class intro_queues{
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>(); // because queue is a interface not class in java :: 
        q.add(12);
        q.add(24);
        q.add(36);
        q.add(48);

        System.out.println(q.peek());// 12
        System.out.println(q.remove()); // 12 is removed from the queue ::
        System.out.println(q);
        System.out.println(q.size()); // 24,36,48


        
    }
    
}