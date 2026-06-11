//write the progaram to find 3^6 = ---

public class number_system8 {
    public static void main(String[] args) {
        int pow = 6;
        int base = 3;
        int ans = 1;
        while(pow>0){
            if((pow&1)==1){
                ans *= base;
            }
            pow = pow>>1;
            base = base *base;
        }
        System.out.println(ans);//1*3^2*3^4 ::
    }
}
