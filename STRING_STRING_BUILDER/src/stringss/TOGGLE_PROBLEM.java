//write the program for toggle means change upper character into lower and vice - versa
// to improve their performance use always string builder
package stringss;
import java.util.*;
public class TOGGLE_PROBLEM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder str = new StringBuilder(sc.nextLine());
       // String str = sc.nextLine();


        for(int i =0;i<str.length();i++){
            boolean flag = true;// we assume it is uppercase
            char ch = str.charAt(i);
            if(ch == ' ') continue;
            int ascii = (int)ch;
            if(ascii>=97){
                flag = false; //is is lowercase
            }
            if(flag == true){
                ascii += 32;//change upper to lower case
                char dh = (char) ascii;
                str.setCharAt(i,dh);
               // str = str.substring(0,i) + dh + str.substring(i+1);
            }else {
                ascii -= 32; // change lower to upper case ::
                char dh = (char) ascii;
                str.setCharAt(i,dh);
               // str = str.substring(0,i) + dh + str.substring(i+1); for string :
            }
        }

        System.out.println(str);

    }

}
