//write the magic number of an number num

public class number_system5 {
    public static void main(String[] args) {
        int num = 3;
        int ans = 0;
        int base = 5;
        while(num>0){
            int digit = num&1;//use & bitwise operator to execute last bit 0011 & 0001 = 1
            ans = ans+digit*base; // 0+1*5.......+5+1*25 == 30
            num = num>>1; //move bits right side 0011 ... 0001...
            base = base*5; // 5*5=25,25*5=125... so on

        }
        System.out.println(ans);
    }
}
