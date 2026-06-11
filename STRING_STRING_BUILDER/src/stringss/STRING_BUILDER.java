package stringss;
import java.util.*;
public class STRING_BUILDER {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder str = new StringBuilder("hello");
        //str.append("world");// don`t add string directly : to the str ::

        //str.setCharAt(0,'m');// it used in builder for change a particular character at index ::
        //System.out.println(str); // mello
        //str.insert(1,'a');
        //System.out.println(str); //haello :: insert means add new char without replacing that element present there
        str.deleteCharAt(0);
        System.out.println(str);//ello remove elemen at 0 ::

    }

}
