//write the program to find how many 1 in bits of the number;;

public class number_system9 {
    public static void main(String[] args) {
        int n = 6;//110 ....2 ones in bits of 6
        //System.out.println(Integer.toBinaryString(n));
        int setbits = set(n);
        System.out.println(setbits);
    }
    public static int set(int n){
        int count =0;
        while (n>0){
            if((n&1)==1){//to check last bit is zero or one ::
                count++;
            }
            n = n>>1;//
        }return count;
    }
}
