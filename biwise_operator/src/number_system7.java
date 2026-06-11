//write the progarm to check it is power of 2 or not

public class number_system7 {
    public static void main(String[] args) {
        int n = 16;
        boolean result = (n&(n-1))==0;
        System.out.println(result);
    }
}
