import java.util.Stack;

public class Pre_To_Post {
    public static void main(String[] args) {
        Stack<String> val = new Stack<>();
        String str = "-9/*+5346";//>>953+4*6/-
        for(int i =str.length()-1;i>=0;i--){
            char ch = str.charAt(i);
            int ascii = (int)ch;
            if(ascii>=48 && ascii<=57){
                String s = ch+"";
                val.push(s);
            }else{
                String v1 = val.pop();
                String v2 = val.pop();
                char p = ch;
                String pst = v1+v2+p;
                val.push(pst);
            }
        }
        System.out.println(val.peek());
    }

}
