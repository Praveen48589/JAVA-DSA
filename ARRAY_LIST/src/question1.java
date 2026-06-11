import java.util.ArrayList;
import java.util.Collections;
public class question1 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
       // Collections.reverse(list);// it is a built in function of the reverse the array list
        //System.out.println(list);
        Collections.sort(list);
        System.out.println(list);// in ascending order
        Collections.sort(list, Collections.reverseOrder());
        System.out.println(list); //in descending order ::

        //System.out.println(list);

    }
    public static void reverse(ArrayList<Integer> list){
        int i = 0;
        int j = list.size() -1;
        while (i<j){
            int temp = Integer.valueOf(list.get(i));
            list.set(i, list.get(j));
            list.set(j,temp);
            i++;
            j--;
        }
    }
}
