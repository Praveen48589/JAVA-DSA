//write the program to calculate the number of digit for for details check out the  notebook::

public class number_system6 {
    public static void main(String[] args) {
        int num = 34567;
        int base = 10;
        int result = (int)(Math.log(num)/Math.log(base))+1;
        System.out.println(result);

    }
}
