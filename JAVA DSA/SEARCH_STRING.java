import java.util.*;


public class SEARCH_STRING {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "praveen";
        char ch = sc.next().charAt(0); // input of character ::
        boolean search = searching(str , ch);
        if(search){
            System.out.println("yes it is present there");
        }else{
            System.out.println("it is not present there");
        }


    }
    public  static boolean searching(String str , char ch){
        if(str.length() == 0){
            return false;
        }
        for(int i =0;i<str.length();i++){
            if(ch == str.charAt(i)){
                return true;
            }
        }
        return false;
    }


}
